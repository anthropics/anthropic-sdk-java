package com.anthropic.bedrock.backends

import com.anthropic.aws.auth.AwsAuthUtil
import com.anthropic.errors.AnthropicIoException
import com.anthropic.internal.credentials.fetchCredentials
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.regions.providers.AwsProfileRegionProvider
import software.amazon.awssdk.regions.providers.AwsRegionProviderChain
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain
import software.amazon.awssdk.regions.providers.SystemSettingsRegionProvider

/**
 * The options for signing in to AWS. The packages of the AWS gateway backend and the Bedrock Mantle
 * backend each have a copy of this class.
 */
internal class AwsSignInOptions {
    var awsCredentialsProvider: AwsCredentialsProvider? = null
    var apiKey: String? = null
    var region: Region? = null
    var baseUrl: String? = null
    var awsAccessKey: String? = null
    var awsSecretAccessKey: String? = null
    var awsSessionToken: String? = null
    var awsProfile: String? = null

    /**
     * Fills in what the options leave open, for the `fromEnv` method of a builder.
     *
     * @param awsCredentialsProvider The provider given to `fromEnv`, which wins over the options.
     * @param envApiKey The API key from the environment, used if no option says how to sign in.
     * @param envBaseUrl The base URL from the environment, which wins over the option.
     */
    fun resolveFromEnv(
        awsCredentialsProvider: AwsCredentialsProvider?,
        envApiKey: String?,
        envBaseUrl: String?,
    ) {
        var effectiveCredentialsProvider = awsCredentialsProvider

        if (effectiveCredentialsProvider == null) {
            val hasExplicitAuth =
                this.awsCredentialsProvider != null ||
                    apiKey != null ||
                    (awsAccessKey != null && awsSecretAccessKey != null) ||
                    awsProfile != null

            if (!hasExplicitAuth) {
                if (envApiKey != null) {
                    apiKey = envApiKey
                } else {
                    effectiveCredentialsProvider = DefaultCredentialsProvider.builder().build()
                }
            }
        }

        if (effectiveCredentialsProvider != null) {
            this.awsCredentialsProvider = effectiveCredentialsProvider

            try {
                fetchCredentials(effectiveCredentialsProvider::resolveCredentials)
            } catch (e: AnthropicIoException) {
                throw e
            } catch (e: Exception) {
                throw IllegalStateException(
                    "No AWS access key ID or AWS secret access key found.",
                    e,
                )
            }
        }

        envBaseUrl?.let { baseUrl = it }

        if (region == null) {
            try {
                region = regionProvider().region
            } catch (e: Exception) {
                if (baseUrl == null) {
                    throw IllegalStateException("No AWS region found.", e)
                }
            }
        }
    }

    private fun regionProvider(): AwsRegionProviderChain {
        val defaultChain = DefaultAwsRegionProviderChain.builder().build()
        // The default chain only reads the region of the default profile.
        return awsProfile?.let {
            AwsRegionProviderChain(
                SystemSettingsRegionProvider(),
                AwsProfileRegionProvider(null, it),
                defaultChain,
            )
        } ?: defaultChain
    }

    /**
     * Makes the credentials provider from the access keys or the profile if there is none yet, and
     * checks that the options go together, for the `build` method of a builder.
     */
    fun complete(skipAuth: Boolean) {
        val accessKey = awsAccessKey
        val secretAccessKey = awsSecretAccessKey
        if (awsCredentialsProvider == null && accessKey != null && secretAccessKey != null) {
            awsCredentialsProvider =
                AwsAuthUtil.providerOf(
                    awsSessionToken?.let {
                        AwsSessionCredentials.create(accessKey, secretAccessKey, it)
                    } ?: AwsBasicCredentials.create(accessKey, secretAccessKey)
                )
        }
        if (awsCredentialsProvider == null) {
            awsCredentialsProvider = awsProfile?.let(ProfileCredentialsProvider::create)
        }

        if (skipAuth) return

        check(awsCredentialsProvider == null || apiKey == null) {
            "An AWS credentials provider or an API key must be set, but not both."
        }
        check(awsCredentialsProvider != null || apiKey != null) {
            "No AWS credentials provider or API key was set."
        }
        check(region != null || baseUrl != null) {
            "A region or base URL must be set when using " +
                if (apiKey == null) "AWS credentials." else "an API key."
        }
    }
}

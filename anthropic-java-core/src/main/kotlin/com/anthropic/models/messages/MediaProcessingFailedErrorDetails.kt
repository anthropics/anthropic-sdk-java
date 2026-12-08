package com.anthropic.models.messages

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * The content of one or more images or documents in the request is corrupt, is not the kind of file
 * that the block takes, or cannot be rendered. Replace or remove each block in `paths`, then retry.
 * Token counting stops at the first PDF that fails, and then lists only that block.
 */
class MediaProcessingFailedErrorDetails
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val errorCode: JsonValue,
    private val paths: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("error_code") @ExcludeMissing errorCode: JsonValue = JsonMissing.of(),
        @JsonProperty("paths") @ExcludeMissing paths: JsonField<List<String>> = JsonMissing.of(),
    ) : this(errorCode, paths, mutableMapOf())

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("media_processing_failed")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("error_code") @ExcludeMissing fun _errorCode(): JsonValue = errorCode

    /**
     * The position of every image or document block you sent that failed with this code, in the
     * order you sent them, nested blocks included, such as `messages.0.content.1`, or
     * `messages.0.content.1.content.0` for a block in a `tool_result` block.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun paths(): List<String> = paths.getRequired("paths")

    /**
     * Returns the raw JSON value of [paths].
     *
     * Unlike [paths], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("paths") @ExcludeMissing fun _paths(): JsonField<List<String>> = paths

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [MediaProcessingFailedErrorDetails].
         *
         * The following fields are required:
         * ```java
         * .paths()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [MediaProcessingFailedErrorDetails] with the required
         * [paths] set to the given value.
         */
        @JvmStatic fun of(paths: List<String>) = builder().paths(paths).build()
    }

    /** A builder for [MediaProcessingFailedErrorDetails]. */
    class Builder internal constructor() {

        private var errorCode: JsonValue = JsonValue.from("media_processing_failed")
        private var paths: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(mediaProcessingFailedErrorDetails: MediaProcessingFailedErrorDetails) =
            apply {
                errorCode = mediaProcessingFailedErrorDetails.errorCode
                paths =
                    mediaProcessingFailedErrorDetails.paths
                        .map { it.toMutableList() }
                        .takeUnless { it.isMissing() }
                additionalProperties =
                    mediaProcessingFailedErrorDetails.additionalProperties.toMutableMap()
            }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("media_processing_failed")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun errorCode(errorCode: JsonValue) = apply { this.errorCode = errorCode }

        /**
         * The position of every image or document block you sent that failed with this code, in the
         * order you sent them, nested blocks included, such as `messages.0.content.1`, or
         * `messages.0.content.1.content.0` for a block in a `tool_result` block.
         */
        fun paths(paths: List<String>) = paths(JsonField.of(paths))

        /**
         * Sets [Builder.paths] to an arbitrary JSON value.
         *
         * You should usually call [Builder.paths] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun paths(paths: JsonField<List<String>>) = apply {
            this.paths = paths.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [paths].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPath(path: String) = apply {
            paths =
                (paths ?: JsonField.of(mutableListOf())).also { checkKnown("paths", it).add(path) }
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [MediaProcessingFailedErrorDetails].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .paths()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MediaProcessingFailedErrorDetails =
            MediaProcessingFailedErrorDetails(
                errorCode,
                checkRequired("paths", paths).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): MediaProcessingFailedErrorDetails = apply {
        if (validated) {
            return@apply
        }

        _errorCode().let {
            if (it != JsonValue.from("media_processing_failed")) {
                throw AnthropicInvalidDataException("'errorCode' is invalid, received $it")
            }
        }
        paths()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: AnthropicInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        errorCode.let { if (it == JsonValue.from("media_processing_failed")) 1 else 0 } +
            (paths.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MediaProcessingFailedErrorDetails &&
            errorCode == other.errorCode &&
            paths == other.paths &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(errorCode, paths, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MediaProcessingFailedErrorDetails{errorCode=$errorCode, paths=$paths, additionalProperties=$additionalProperties}"
}

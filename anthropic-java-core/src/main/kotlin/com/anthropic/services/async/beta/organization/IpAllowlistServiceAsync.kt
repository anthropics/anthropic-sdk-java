package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlist
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistRetrieveParams
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface IpAllowlistServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): IpAllowlistServiceAsync

    /**
     * Retrieve the organization's IP allowlist and whether it is enforced.
     *
     * **Accepted credentials:** in a Claude Enterprise organization, an organization-level Admin
     * API key with the `read:ip_allowlist`, `write:ip_allowlist` or `read:org_audit` scope. In a
     * Claude Console organization, an Admin API key, an OAuth access token with the `org:admin`
     * scope, or a personal key or service account key that isn't scoped to a workspace and whose
     * linked account has the admin role.
     *
     * While the list is enforced and holds a range, a request from an address outside it returns
     * `403`.
     *
     * Every request must include the beta header `anthropic-beta: admin-ip-allowlist-2026-10-22`. A
     * request without it, or from an organization not enabled for this beta, returns `404`. The IP
     * Allowlist API is in beta and is available to Claude Enterprise and Claude Console
     * organizations. It is not available to organizations managed through a cloud provider.
     *
     * @throws com.anthropic.models.OrganizationTypeNotSupportedException
     * @throws com.anthropic.models.beta.BetaIpNotInAllowedRangeException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun retrieve(): CompletableFuture<BetaIpAllowlist> = retrieve(IpAllowlistRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        params: IpAllowlistRetrieveParams = IpAllowlistRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaIpAllowlist>

    /** @see retrieve */
    fun retrieve(
        params: IpAllowlistRetrieveParams = IpAllowlistRetrieveParams.none()
    ): CompletableFuture<BetaIpAllowlist> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(requestOptions: RequestOptions): CompletableFuture<BetaIpAllowlist> =
        retrieve(IpAllowlistRetrieveParams.none(), requestOptions)

    /**
     * Replace the organization's IP allowlist with a new list, in one atomic write. Ranges the
     * request leaves out are removed. This does not turn enforcement on or off.
     *
     * Send the `ip_ranges_version` from the read the change is based on. If the list has changed
     * since then and the request would change it, the request returns `409` with the error code
     * `ip_allowlist_version_mismatch`: read the list again, reapply your change to it, and send the
     * new version.
     *
     * While the list is enforced, it cannot be empty and must include the address the request comes
     * from. Only that address is checked, so a replace can shut out your other systems. A change
     * normally applies within about 15 minutes and can take longer. Until then, a removed range can
     * still be accepted and an added one refused, so wait before you move traffic to a new range.
     *
     * A request cannot grow the list past 1,000 ranges, and a new range can be no broader than `/8`
     * in IPv4 or `/32` in IPv6. One request can add and remove up to 450 ranges in total, so make a
     * larger change over several requests.
     *
     * An SDK can retry a request by itself, so an error can follow an attempt that applied. Wait a
     * few seconds and read the list before you retry.
     *
     * **Accepted credentials:** in a Claude Enterprise organization, an organization-level Admin
     * API key with the `write:ip_allowlist` scope. In a Claude Console organization, an Admin API
     * key, an OAuth access token with the `org:admin` scope, or a personal key or service account
     * key that isn't scoped to a workspace and whose linked account has the admin role.
     *
     * While the list is enforced and holds a range, a request from an address outside it returns
     * `403`.
     *
     * Every request must include the beta header `anthropic-beta: admin-ip-allowlist-2026-10-22`. A
     * request without it, or from an organization not enabled for this beta, returns `404`. The IP
     * Allowlist API is in beta and is available to Claude Enterprise and Claude Console
     * organizations. It is not available to organizations managed through a cloud provider.
     *
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistCannotRemoveLastRangeException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistDuplicateRangeException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistRangeTooBroadException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyChangesException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistTooManyRangesException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistWouldLockOutException
     * @throws com.anthropic.models.OrganizationTypeNotSupportedException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistChangesDisabledException
     * @throws com.anthropic.models.beta.BetaIpNotInAllowedRangeException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistBusyException
     * @throws
     *   com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlistVersionMismatchException
     */
    fun update(params: IpAllowlistUpdateParams): CompletableFuture<BetaIpAllowlist> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: IpAllowlistUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaIpAllowlist>

    /**
     * A view of [IpAllowlistServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IpAllowlistServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/ip_allowlist`, but is otherwise
         * the same as [IpAllowlistServiceAsync.retrieve].
         */
        fun retrieve(): CompletableFuture<HttpResponseFor<BetaIpAllowlist>> =
            retrieve(IpAllowlistRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            params: IpAllowlistRetrieveParams = IpAllowlistRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaIpAllowlist>>

        /** @see retrieve */
        fun retrieve(
            params: IpAllowlistRetrieveParams = IpAllowlistRetrieveParams.none()
        ): CompletableFuture<HttpResponseFor<BetaIpAllowlist>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BetaIpAllowlist>> =
            retrieve(IpAllowlistRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/organizations/ip_allowlist`, but is otherwise
         * the same as [IpAllowlistServiceAsync.update].
         */
        fun update(
            params: IpAllowlistUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaIpAllowlist>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: IpAllowlistUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaIpAllowlist>>
    }
}

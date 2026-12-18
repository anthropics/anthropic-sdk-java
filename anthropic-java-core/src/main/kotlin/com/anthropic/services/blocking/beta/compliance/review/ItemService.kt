package com.anthropic.services.blocking.beta.compliance.review

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.compliance.review.items.BetaComplianceReviewItem
import com.anthropic.models.beta.compliance.review.items.ItemRetrieveParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface ItemService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemService

    /**
     * Get a message that Anthropic flagged for your organization to review, including its request
     * and response. If the message was recorded with a user profile, send the profile's ID in the
     * `anthropic-user-profile-id` header.
     *
     * In a Claude Console organization, use an OAuth token with the `flagged_messages:read` scope.
     * Its user or service account must have the Admin role.
     *
     * For a Compliance Access Key, use the `read:compliance_review_items` scope. If the key belongs
     * to a parent organization or to an organization under one, you can use
     * `read:compliance_user_data` or `read:org_audit` instead.
     *
     * You'll get the same 404 whether the message doesn't exist, isn't flagged or can't be read
     * with your credential. You may also get a 404 if a flagged message is outside your
     * credential's organization or belongs to your end customer's user profile or Workspace.
     *
     * If your encryption key or storage bucket refuses the read, you'll get a 400 with
     * `error.details.error_code` set to `cmek_key_disabled`, `storage_bucket_unreadable` or
     * `customer_storage_refusal_unattributed`.
     */
    fun retrieve(itemId: String): BetaComplianceReviewItem =
        retrieve(itemId, ItemRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        itemId: String,
        params: ItemRetrieveParams = ItemRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaComplianceReviewItem =
        retrieve(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        itemId: String,
        params: ItemRetrieveParams = ItemRetrieveParams.none(),
    ): BetaComplianceReviewItem = retrieve(itemId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ItemRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaComplianceReviewItem

    /** @see retrieve */
    fun retrieve(params: ItemRetrieveParams): BetaComplianceReviewItem =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(itemId: String, requestOptions: RequestOptions): BetaComplianceReviewItem =
        retrieve(itemId, ItemRetrieveParams.none(), requestOptions)

    /** A view of [ItemService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/compliance/review/items/{item_id}`, but is
         * otherwise the same as [ItemService.retrieve].
         */
        @MustBeClosed
        fun retrieve(itemId: String): HttpResponseFor<BetaComplianceReviewItem> =
            retrieve(itemId, ItemRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            itemId: String,
            params: ItemRetrieveParams = ItemRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaComplianceReviewItem> =
            retrieve(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            itemId: String,
            params: ItemRetrieveParams = ItemRetrieveParams.none(),
        ): HttpResponseFor<BetaComplianceReviewItem> =
            retrieve(itemId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ItemRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaComplianceReviewItem>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ItemRetrieveParams): HttpResponseFor<BetaComplianceReviewItem> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            itemId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaComplianceReviewItem> =
            retrieve(itemId, ItemRetrieveParams.none(), requestOptions)
    }
}

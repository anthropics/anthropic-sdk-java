package com.anthropic.services.async.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.organization.telemetrydestinations.DeletedTelemetryDestination
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestination
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationCreateParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationDeleteParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationListPageAsync
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationListParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationRetrieveParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationTestParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationTestResponse
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationUpdateParams
import com.anthropic.services.async.organization.telemetrydestinations.WorkspaceServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TelemetryDestinationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TelemetryDestinationServiceAsync

    fun workspaces(): WorkspaceServiceAsync

    /**
     * Register an OpenTelemetry destination for the organization.
     *
     * The destination starts in state `enabled`. An organization can have at most 10 destinations,
     * including disabled ones.
     *
     * See the
     * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api#add-a-destination)
     * to learn more about adding a destination.
     */
    fun create(params: TelemetryDestinationCreateParams): CompletableFuture<TelemetryDestination> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TelemetryDestinationCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestination>

    /**
     * Read a destination's configuration, state, and most recent delivery results.
     *
     * See the
     * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api#delivery-and-health)
     * to learn how the API delivers spans and when it disables a destination.
     */
    fun retrieve(destinationId: String): CompletableFuture<TelemetryDestination> =
        retrieve(destinationId, TelemetryDestinationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        destinationId: String,
        params: TelemetryDestinationRetrieveParams = TelemetryDestinationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestination> =
        retrieve(params.toBuilder().destinationId(destinationId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        destinationId: String,
        params: TelemetryDestinationRetrieveParams = TelemetryDestinationRetrieveParams.none(),
    ): CompletableFuture<TelemetryDestination> =
        retrieve(destinationId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TelemetryDestinationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestination>

    /** @see retrieve */
    fun retrieve(
        params: TelemetryDestinationRetrieveParams
    ): CompletableFuture<TelemetryDestination> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        destinationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestination> =
        retrieve(destinationId, TelemetryDestinationRetrieveParams.none(), requestOptions)

    /**
     * Change a telemetry destination's settings, its state, or which workspaces it covers.
     *
     * Send at least one field. Omitted fields keep their stored values, except the registered
     * headers, which a change of the endpoint's hostname or port removes. Only `display_name`,
     * `traces`, `traces.endpoint_url`, `traces.content_mode`, `traces.max_content_bytes`, and
     * individual `headers` values accept `null`.
     *
     * If another request changes the destination while the update runs, the API returns a 409
     * `conflict_error`. Read the destination again, then retry the update.
     *
     * See the
     * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api#delivery-and-health)
     * to learn more about changing a destination.
     */
    fun update(destinationId: String): CompletableFuture<TelemetryDestination> =
        update(destinationId, TelemetryDestinationUpdateParams.none())

    /** @see update */
    fun update(
        destinationId: String,
        params: TelemetryDestinationUpdateParams = TelemetryDestinationUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestination> =
        update(params.toBuilder().destinationId(destinationId).build(), requestOptions)

    /** @see update */
    fun update(
        destinationId: String,
        params: TelemetryDestinationUpdateParams = TelemetryDestinationUpdateParams.none(),
    ): CompletableFuture<TelemetryDestination> =
        update(destinationId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TelemetryDestinationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestination>

    /** @see update */
    fun update(params: TelemetryDestinationUpdateParams): CompletableFuture<TelemetryDestination> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        destinationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestination> =
        update(destinationId, TelemetryDestinationUpdateParams.none(), requestOptions)

    /**
     * List the organization's destinations, newest first, optionally only those that cover given
     * workspaces.
     *
     * See the
     * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api)
     * to learn more about destinations.
     */
    fun list(): CompletableFuture<TelemetryDestinationListPageAsync> =
        list(TelemetryDestinationListParams.none())

    /** @see list */
    fun list(
        params: TelemetryDestinationListParams = TelemetryDestinationListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestinationListPageAsync>

    /** @see list */
    fun list(
        params: TelemetryDestinationListParams = TelemetryDestinationListParams.none()
    ): CompletableFuture<TelemetryDestinationListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<TelemetryDestinationListPageAsync> =
        list(TelemetryDestinationListParams.none(), requestOptions)

    /**
     * Delete a destination and its workspace list.
     *
     * The API stops sending spans to the destination. The spans of the workspaces it covered still
     * go to the other destinations that cover them. A deleted destination can't be read, listed, or
     * restored.
     *
     * See the
     * [OpenTelemetry export guide](https://platform.claude.com/docs/en/manage-claude/opentelemetry/api#delivery-and-health)
     * to learn more about managing a destination.
     */
    fun delete(destinationId: String): CompletableFuture<DeletedTelemetryDestination> =
        delete(destinationId, TelemetryDestinationDeleteParams.none())

    /** @see delete */
    fun delete(
        destinationId: String,
        params: TelemetryDestinationDeleteParams = TelemetryDestinationDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DeletedTelemetryDestination> =
        delete(params.toBuilder().destinationId(destinationId).build(), requestOptions)

    /** @see delete */
    fun delete(
        destinationId: String,
        params: TelemetryDestinationDeleteParams = TelemetryDestinationDeleteParams.none(),
    ): CompletableFuture<DeletedTelemetryDestination> =
        delete(destinationId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TelemetryDestinationDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DeletedTelemetryDestination>

    /** @see delete */
    fun delete(
        params: TelemetryDestinationDeleteParams
    ): CompletableFuture<DeletedTelemetryDestination> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        destinationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<DeletedTelemetryDestination> =
        delete(destinationId, TelemetryDestinationDeleteParams.none(), requestOptions)

    /**
     * Send one test span, named `anthropic.test`, to the destination with its registered headers,
     * once and without retries, and report the destination's answer. The response is 200 whether or
     * not the destination answered with a 2xx status: its `result` has the type `success`, or the
     * type `failure` and the reason in `error`. The destination's configuration, `state` and
     * `delivery_health` do not change. A disabled destination can be tested too. Wait 10 seconds
     * between tests of one destination; a request that comes sooner may be answered with
     * status 429.
     */
    fun test(destinationId: String): CompletableFuture<TelemetryDestinationTestResponse> =
        test(destinationId, TelemetryDestinationTestParams.none())

    /** @see test */
    fun test(
        destinationId: String,
        params: TelemetryDestinationTestParams = TelemetryDestinationTestParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestinationTestResponse> =
        test(params.toBuilder().destinationId(destinationId).build(), requestOptions)

    /** @see test */
    fun test(
        destinationId: String,
        params: TelemetryDestinationTestParams = TelemetryDestinationTestParams.none(),
    ): CompletableFuture<TelemetryDestinationTestResponse> =
        test(destinationId, params, RequestOptions.none())

    /** @see test */
    fun test(
        params: TelemetryDestinationTestParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TelemetryDestinationTestResponse>

    /** @see test */
    fun test(
        params: TelemetryDestinationTestParams
    ): CompletableFuture<TelemetryDestinationTestResponse> = test(params, RequestOptions.none())

    /** @see test */
    fun test(
        destinationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestinationTestResponse> =
        test(destinationId, TelemetryDestinationTestParams.none(), requestOptions)

    /**
     * A view of [TelemetryDestinationServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TelemetryDestinationServiceAsync.WithRawResponse

        fun workspaces(): WorkspaceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/organizations/telemetry_destinations`, but is
         * otherwise the same as [TelemetryDestinationServiceAsync.create].
         */
        fun create(
            params: TelemetryDestinationCreateParams
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: TelemetryDestinationCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/telemetry_destinations/{destination_id}`, but is otherwise the same as
         * [TelemetryDestinationServiceAsync.retrieve].
         */
        fun retrieve(
            destinationId: String
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieve(destinationId, TelemetryDestinationRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            destinationId: String,
            params: TelemetryDestinationRetrieveParams = TelemetryDestinationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieve(params.toBuilder().destinationId(destinationId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            destinationId: String,
            params: TelemetryDestinationRetrieveParams = TelemetryDestinationRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieve(destinationId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TelemetryDestinationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>>

        /** @see retrieve */
        fun retrieve(
            params: TelemetryDestinationRetrieveParams
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            destinationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieve(destinationId, TelemetryDestinationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/telemetry_destinations/{destination_id}`, but is otherwise the same as
         * [TelemetryDestinationServiceAsync.update].
         */
        fun update(
            destinationId: String
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            update(destinationId, TelemetryDestinationUpdateParams.none())

        /** @see update */
        fun update(
            destinationId: String,
            params: TelemetryDestinationUpdateParams = TelemetryDestinationUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            update(params.toBuilder().destinationId(destinationId).build(), requestOptions)

        /** @see update */
        fun update(
            destinationId: String,
            params: TelemetryDestinationUpdateParams = TelemetryDestinationUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            update(destinationId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TelemetryDestinationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>>

        /** @see update */
        fun update(
            params: TelemetryDestinationUpdateParams
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            destinationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            update(destinationId, TelemetryDestinationUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/telemetry_destinations`, but is
         * otherwise the same as [TelemetryDestinationServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<TelemetryDestinationListPageAsync>> =
            list(TelemetryDestinationListParams.none())

        /** @see list */
        fun list(
            params: TelemetryDestinationListParams = TelemetryDestinationListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationListPageAsync>>

        /** @see list */
        fun list(
            params: TelemetryDestinationListParams = TelemetryDestinationListParams.none()
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationListPageAsync>> =
            list(TelemetryDestinationListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/organizations/telemetry_destinations/{destination_id}`, but is otherwise the same as
         * [TelemetryDestinationServiceAsync.delete].
         */
        fun delete(
            destinationId: String
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            delete(destinationId, TelemetryDestinationDeleteParams.none())

        /** @see delete */
        fun delete(
            destinationId: String,
            params: TelemetryDestinationDeleteParams = TelemetryDestinationDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            delete(params.toBuilder().destinationId(destinationId).build(), requestOptions)

        /** @see delete */
        fun delete(
            destinationId: String,
            params: TelemetryDestinationDeleteParams = TelemetryDestinationDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            delete(destinationId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: TelemetryDestinationDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>>

        /** @see delete */
        fun delete(
            params: TelemetryDestinationDeleteParams
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            destinationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            delete(destinationId, TelemetryDestinationDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/telemetry_destinations/{destination_id}/test`, but is otherwise the
         * same as [TelemetryDestinationServiceAsync.test].
         */
        fun test(
            destinationId: String
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            test(destinationId, TelemetryDestinationTestParams.none())

        /** @see test */
        fun test(
            destinationId: String,
            params: TelemetryDestinationTestParams = TelemetryDestinationTestParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            test(params.toBuilder().destinationId(destinationId).build(), requestOptions)

        /** @see test */
        fun test(
            destinationId: String,
            params: TelemetryDestinationTestParams = TelemetryDestinationTestParams.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            test(destinationId, params, RequestOptions.none())

        /** @see test */
        fun test(
            params: TelemetryDestinationTestParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>>

        /** @see test */
        fun test(
            params: TelemetryDestinationTestParams
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            test(params, RequestOptions.none())

        /** @see test */
        fun test(
            destinationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            test(destinationId, TelemetryDestinationTestParams.none(), requestOptions)
    }
}

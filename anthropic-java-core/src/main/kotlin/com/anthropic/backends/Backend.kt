package com.anthropic.backends

import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import java.util.Optional

/**
 * An interface that represents adaptations required to support different backend AI services.
 * Different backends may require different credentials, request headers, request authorization,
 * request signatures, response handlers and endpoint URLs. Implementations of this interface may
 * define the information and handling appropriate for each backend service.
 *
 * When a backend is no longer needed, such as when the client it is associated with is closed and
 * discarded, [close] must be called on the backend to ensure any resources it is using are
 * released.
 */
interface Backend {
    /**
     * Gets the backend service's base URL identifying the network address of the service that will
     * be accessed by this backend.
     *
     * The client builder adopts this as the client's base URL when the client is built; each
     * request then carries its own base URL, which is what the transport uses.
     */
    fun baseUrl(): String

    /**
     * Prepares the request for use by the backend service. Changes may be made to the request to
     * adapt it for backends other than the default Anthropic backend.
     *
     * Changes may be made to the headers, path segments, query parameters, and body content to suit
     * the requirements of the backend where they differ from the default Anthropic backend. All
     * changes that may affect the resolution of the full URL for the request _must_ be made by this
     * method.
     *
     * Changes specifically related to request authorization or signing should be performed by the
     * implementation of [authorizeRequest].
     *
     * If no changes are required, the given request can be returned unchanged. This is the behavior
     * of the default implementation.
     */
    fun prepareRequest(request: HttpRequest): HttpRequest {
        return request
    }

    /**
     * Prepares the request as the one-argument [prepareRequest] does, for a backend that also needs
     * the [qualifiers] of the request's operation. This is the method the client calls.
     *
     * The [qualifiers] are the pairs that tell apart operations with the same method and path. They
     * are not part of the request and are never sent.
     *
     * The default implementation ignores the [qualifiers] and calls the one-argument
     * [prepareRequest], so a backend with no use for them overrides only that method. A backend
     * that overrides this method overrides that one as well, because a client from a version
     * without this method calls it.
     */
    fun prepareRequest(request: HttpRequest, qualifiers: Map<String, String>): HttpRequest =
        prepareRequest(request)

    /**
     * Authorizes the given request and returns the new authorized request. The URL of the request
     * will be resolved fully _before_ this method is called.
     *
     * Changes will typically include the addition of authorization headers or signature headers.
     * Other changes not directly related to authorization should be performed by [prepareRequest].
     *
     * If the request already carries authorization headers (e.g., added by an interceptor or set at
     * the request level), implementations must return the request unchanged rather than fail, so
     * that interceptors and per-request options can manage credentials themselves.
     *
     * Where a backend does not require request authorization or other related changes to the
     * request, the given [HttpRequest] may be returned unchanged. This is the behavior of the
     * default implementation.
     */
    fun authorizeRequest(request: HttpRequest): HttpRequest {
        return request
    }

    /**
     * Prepares the response returned by the backend service. This allows changes to be made to the
     * response to adapt it for backend services other than the default Anthropic backend service.
     * The adaptations make the response appear to come from that default Anthropic backend.
     *
     * If no changes are required, the given response can be returned unchanged. This is the
     * behavior of the default implementation.
     */
    fun prepareResponse(response: HttpResponse): HttpResponse {
        return response
    }

    /**
     * Prepares the response that the backend service returned to [request], for a backend whose
     * changes to a response depend on the request. [request] is the request as it was sent, after
     * [prepareRequest] and [authorizeRequest].
     *
     * This is the method the client calls. The default implementation ignores [request] and calls
     * the one that takes only the response, so a backend with no use for [request] overrides only
     * that method. A backend that overrides this method overrides that one as well, because a
     * client from a version without this method calls it.
     */
    fun prepareResponse(request: HttpRequest, response: HttpResponse): HttpResponse =
        prepareResponse(response)

    /**
     * Returns whether the backend service takes the `thread` field of the Messages API.
     *
     * The default implementation returns `true`, so the service answers for itself. Override it to
     * return `false` for a service that is known to take no message threads.
     */
    fun supportsMessageThreads(): Boolean = true

    /**
     * The `gen_ai.provider.name` attribute of the OpenTelemetry spans of a client that uses this
     * backend: the platform that serves the requests. `aws.bedrock` on Amazon Bedrock, including
     * its Mantle endpoint, `gcp.vertex_ai` on Vertex AI, and `anthropic` for every other backend,
     * because Anthropic runs the service each of them calls.
     */
    fun openTelemetryProviderName(): String = "anthropic"

    /**
     * The platform of this backend in the instrumentation scope of the OpenTelemetry spans of a
     * client that uses it: `bedrock` gives the spans the scope `com.anthropic.sdk.java.bedrock`.
     * Empty for a backend with no platform of its own, whose spans have the scope
     * `com.anthropic.sdk.java`.
     */
    fun openTelemetryPlatform(): Optional<String> = Optional.empty()

    /**
     * Closes any streams and releases any resources used by this backend. For example, an
     * implementation might use this to shut down a thread pool that will no longer be needed.
     */
    fun close()
}

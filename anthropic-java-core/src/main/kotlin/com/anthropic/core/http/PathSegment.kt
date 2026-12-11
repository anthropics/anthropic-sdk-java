@file:JvmName("PathSegment")

package com.anthropic.core.http

/**
 * Percent-encodes this string as one segment of a URL's path.
 *
 * **This is an internal function.** It is visible only because the SDK's HTTP client module calls
 * it, and it may change without notice.
 */
@JvmSynthetic
fun String.encodePathSegment(): String {
    if (all { it.code < 128 && PATH_SEGMENT_CHARS_TO_KEEP[it.code] }) {
        return this
    }
    return buildString {
        for (byte in this@encodePathSegment.toByteArray()) {
            val code = byte.toInt() and 0xFF
            if (code < 128 && PATH_SEGMENT_CHARS_TO_KEEP[code]) {
                append(code.toChar())
            } else {
                append('%')
                    .append("0123456789ABCDEF"[code shr 4])
                    .append("0123456789ABCDEF"[code and 0xF])
            }
        }
    }
}

private val PATH_SEGMENT_CHARS_TO_KEEP =
    BooleanArray(128) {
        val char = it.toChar()
        char in 'A'..'Z' || char in 'a'..'z' || char in '0'..'9' || char in "-._~!$&'()*+,;=:@"
    }

package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StorageNotReadyErrorDetailsTest {

    @Test
    fun create() {
        val storageNotReadyErrorDetails = StorageNotReadyErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val storageNotReadyErrorDetails = StorageNotReadyErrorDetails.builder().build()

        val roundtrippedStorageNotReadyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(storageNotReadyErrorDetails),
                jacksonTypeRef<StorageNotReadyErrorDetails>(),
            )

        assertThat(roundtrippedStorageNotReadyErrorDetails).isEqualTo(storageNotReadyErrorDetails)
    }
}

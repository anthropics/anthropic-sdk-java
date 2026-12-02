package com.anthropic.core

import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.fasterxml.jackson.module.kotlin.readValue
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BaseDeserializerTest {

    // Only the mapper's own type factory knows `Optional`, which `Jdk8Module` teaches it.
    @JsonDeserialize(using = Union.Deserializer::class)
    internal class Union(val number: Optional<Int>?, val boolean: Optional<Boolean>?) {

        internal class Deserializer : BaseDeserializer<Union>(Union::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Union =
                Union(
                    number = tryDeserialize(node, jacksonTypeRef<Optional<Int>>()),
                    boolean = tryDeserialize(node, jacksonTypeRef<Optional<Boolean>>()),
                )
        }
    }

    @Test
    fun tryDeserialize_whenTypesShareRawClass_readsEachAsItsOwnType() {
        val union = jsonMapper().readValue<Union>("true")

        assertThat(union.number).isNull()
        assertThat(union.boolean).contains(true)
    }
}

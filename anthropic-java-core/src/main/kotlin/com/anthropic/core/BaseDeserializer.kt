package com.anthropic.core

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.BeanProperty
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JavaType
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.ObjectReader
import com.fasterxml.jackson.databind.deser.ContextualDeserializer
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.type.TypeFactory
import java.lang.reflect.Type
import java.util.concurrent.ConcurrentHashMap
import kotlin.reflect.KClass

abstract class BaseDeserializer<T : Any>(type: KClass<T>) :
    StdDeserializer<T>(type.java), ContextualDeserializer {

    // Jackson resolves a `TypeReference` through a bounded cache that all threads contend for.
    private val javaTypes = ConcurrentHashMap<Type, JavaType>()

    override fun createContextual(
        context: DeserializationContext,
        property: BeanProperty?,
    ): JsonDeserializer<T> = this

    override fun deserialize(parser: JsonParser, context: DeserializationContext): T =
        parser.codec.deserialize(parser.readValueAsTree())

    protected abstract fun ObjectCodec.deserialize(node: JsonNode): T

    protected fun <T> ObjectCodec.tryDeserialize(node: JsonNode, type: TypeReference<T>): T? =
        tryDeserialize(node, javaTypes.getOrPut(type.type) { typeFactory().constructType(type) })

    protected fun <T> ObjectCodec.tryDeserialize(node: JsonNode, type: JavaType): T? =
        try {
            readValue(treeAsTokens(node), type)
        } catch (e: Exception) {
            null
        }

    private fun ObjectCodec.typeFactory(): TypeFactory =
        if (this is ObjectReader) typeFactory else (this as ObjectMapper).typeFactory
}

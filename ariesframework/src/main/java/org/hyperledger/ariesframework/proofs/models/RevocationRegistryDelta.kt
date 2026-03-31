package org.hyperledger.ariesframework.proofs.models

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@InternalSerializationApi @Serializable
data class VersionedRevocationRegistryDelta(
    val ver: String,
    val value: RevocationRegistryDelta,
)

@InternalSerializationApi @Serializable
data class RevocationRegistryDelta(
    val prevAccum: String? = null,
    val accum: String,
    val issued: List<Int>? = null,
    val revoked: List<Int>? = null,
) {
    fun toJsonString(): String {
        return Json.encodeToString(this)
    }

    fun toVersionedJson(): String {
        return Json.encodeToString(VersionedRevocationRegistryDelta("1.0", this))
    }
}

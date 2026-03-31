package org.hyperledger.ariesframework.proofs.models

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
data class ProofAttributeInfo(
    val name: String? = null,
    val names: List<String>? = null,
    @SerialName("non_revoked")
    val nonRevoked: RevocationInterval? = null,
    val restrictions: List<AttributeFilter>? = null,
)

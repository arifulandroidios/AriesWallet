package org.hyperledger.ariesframework.proofs.models

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
data class RequestedProof(
    @SerialName("revealed_attrs")
    val revealedAttributes: Map<String, ProofAttribute>,
    @SerialName("self_attested_attrs")
    val selfAttestedAttributes: Map<String, String>,
)

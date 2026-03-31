package org.hyperledger.ariesframework.proofs.models

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
class RevocationInterval(
    val from: Int? = null,
    val to: Int? = null,
)

package org.hyperledger.ariesframework.connection.models.didauth

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
class ReferencedAuthentication(
    val type: String,
    val publicKey: String,
) : Authentication()

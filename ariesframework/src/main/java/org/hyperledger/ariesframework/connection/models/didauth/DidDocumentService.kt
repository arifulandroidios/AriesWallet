package org.hyperledger.ariesframework.connection.models.didauth

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
@SerialName("DidDocumentService")
class DidDocumentService(
    override val id: String,
    val serviceEndpoint: String,
) : DidDocService()

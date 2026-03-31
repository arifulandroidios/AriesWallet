package org.hyperledger.ariesframework.connection.models.didauth

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
@SerialName("DIDCommMessaging")
open class DidCommV2Service(
    override val id: String,
    val serviceEndpoint: ServiceEndpoint,
) : DidDocService()

@InternalSerializationApi @Serializable
class ServiceEndpoint(
    val uri: String,
    val routingKeys: List<String>? = null,
    val accept: List<String>? = null,
)

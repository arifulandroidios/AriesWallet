package org.hyperledger.ariesframework.basicmessage.messages

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable
import org.hyperledger.ariesframework.agent.AgentMessage

@InternalSerializationApi @Serializable
class BasicMessage(
    val content: String,
) : AgentMessage(generateId(), BasicMessage.type) {
    companion object {
        const val type = "https://didcomm.org/basicmessage/1.0/message"
    }
}

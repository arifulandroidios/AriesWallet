package org.hyperledger.ariesframework.proofs.messages

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable
import org.hyperledger.ariesframework.AckStatus
import org.hyperledger.ariesframework.agent.AgentMessage
import org.hyperledger.ariesframework.agent.decorators.ThreadDecorator

@InternalSerializationApi @Serializable
class PresentationAckMessage private constructor(
    val status: AckStatus,
) : AgentMessage(generateId(), PresentationAckMessage.type) {
    constructor(threadId: String, status: AckStatus) : this(status) {
        thread = ThreadDecorator(threadId)
    }
    companion object {
        const val type = "https://didcomm.org/present-proof/1.0/ack"
    }

    override fun requestResponse(): Boolean {
        return false
    }
}

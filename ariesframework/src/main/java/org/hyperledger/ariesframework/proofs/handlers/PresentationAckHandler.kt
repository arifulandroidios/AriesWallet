package org.hyperledger.ariesframework.proofs.handlers

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.InboundMessageContext
import org.hyperledger.ariesframework.OutboundMessage
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.agent.MessageHandler
import org.hyperledger.ariesframework.proofs.messages.PresentationAckMessage

class PresentationAckHandler(val agent: Agent) : MessageHandler {
    @OptIn(InternalSerializationApi::class)
    override val messageType = PresentationAckMessage.type

    @OptIn(InternalSerializationApi::class)
    override suspend fun handle(messageContext: InboundMessageContext): OutboundMessage? {
        agent.proofService.processAck(messageContext)
        return null
    }
}

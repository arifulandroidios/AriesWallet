package org.hyperledger.ariesframework.connection.handlers

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.InboundMessageContext
import org.hyperledger.ariesframework.OutboundMessage
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.agent.MessageHandler
import org.hyperledger.ariesframework.connection.messages.ConnectionResponseMessage

class ConnectionResponseHandler(val agent: Agent) : MessageHandler {
    @OptIn(InternalSerializationApi::class)
    override val messageType = ConnectionResponseMessage.type

    @OptIn(InternalSerializationApi::class)
    override suspend fun handle(messageContext: InboundMessageContext): OutboundMessage? {
        val connectionRecord = agent.connectionService.processResponse(messageContext)
        if (connectionRecord.autoAcceptConnection == true || agent.agentConfig.autoAcceptConnections) {
            return agent.connectionService.createTrustPing(connectionRecord.id, false)
        }

        return null
    }
}

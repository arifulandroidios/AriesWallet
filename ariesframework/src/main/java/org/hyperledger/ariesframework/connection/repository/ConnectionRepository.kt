package org.hyperledger.ariesframework.connection.repository

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.storage.Repository

@OptIn(InternalSerializationApi::class)
class ConnectionRepository(agent: Agent) : Repository<ConnectionRecord>(ConnectionRecord::class, agent)

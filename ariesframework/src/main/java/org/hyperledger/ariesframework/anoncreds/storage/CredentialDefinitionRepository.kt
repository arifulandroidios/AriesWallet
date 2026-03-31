package org.hyperledger.ariesframework.anoncreds.storage

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.storage.Repository

@OptIn(InternalSerializationApi::class)
class CredentialDefinitionRepository(agent: Agent) : Repository<CredentialDefinitionRecord>(
    CredentialDefinitionRecord::class,
    agent,
) {
    suspend fun getByCredDefId(credDefId: String): CredentialDefinitionRecord {
        return getSingleByQuery("{\"credDefId\": \"$credDefId\"}")
    }
}

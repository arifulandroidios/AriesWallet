package org.hyperledger.ariesframework.anoncreds.storage

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.agent.Agent
import org.hyperledger.ariesframework.storage.Repository

@OptIn(InternalSerializationApi::class)
class CredentialRepository(agent: Agent) : Repository<CredentialRecord>(
    CredentialRecord::class,
    agent,
) {
    suspend fun getByCredentialId(credentialId: String): CredentialRecord {
        return getSingleByQuery("{\"credentialId\": \"$credentialId\"}")
    }
}

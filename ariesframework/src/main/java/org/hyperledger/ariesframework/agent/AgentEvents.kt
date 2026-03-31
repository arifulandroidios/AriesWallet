package org.hyperledger.ariesframework.agent

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.connection.repository.ConnectionRecord
import org.hyperledger.ariesframework.credentials.repository.CredentialExchangeRecord
import org.hyperledger.ariesframework.oob.repository.OutOfBandRecord
import org.hyperledger.ariesframework.problemreports.messages.BaseProblemReportMessage
import org.hyperledger.ariesframework.proofs.repository.ProofExchangeRecord
import org.hyperledger.ariesframework.routing.repository.MediationRecord

sealed interface AgentEvents {
    class ConnectionEvent
    @OptIn(InternalSerializationApi::class)
    constructor(val record: ConnectionRecord) : AgentEvents
    class MediationEvent(val record: MediationRecord) : AgentEvents
    class OutOfBandEvent
    @OptIn(InternalSerializationApi::class)
    constructor(val record: OutOfBandRecord) : AgentEvents
    class CredentialEvent
    @OptIn(InternalSerializationApi::class)
    constructor(val record: CredentialExchangeRecord) : AgentEvents
    class ProofEvent
    @OptIn(InternalSerializationApi::class)
    constructor(val record: ProofExchangeRecord) : AgentEvents
    class BasicMessageEvent(val message: String) : AgentEvents
    class ProblemReportEvent
    @OptIn(InternalSerializationApi::class)
    constructor(val message: BaseProblemReportMessage) : AgentEvents
    class CredentialEventV2
    @OptIn(InternalSerializationApi::class)
    constructor(val record: CredentialExchangeRecord) : AgentEvents
}

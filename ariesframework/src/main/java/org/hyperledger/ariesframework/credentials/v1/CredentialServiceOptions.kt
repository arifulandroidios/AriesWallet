package org.hyperledger.ariesframework.credentials.v1

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.connection.repository.ConnectionRecord
import org.hyperledger.ariesframework.credentials.models.AutoAcceptCredential
import org.hyperledger.ariesframework.credentials.models.CredentialPreviewAttribute
import org.hyperledger.ariesframework.credentials.v1.models.CredentialPreview

class CreateProposalOptions
@OptIn(InternalSerializationApi::class)
constructor(
    val connection: ConnectionRecord,
    val credentialPreview: CredentialPreview? = null,
    val schemaIssuerDid: String? = null,
    val schemaId: String? = null,
    val schemaName: String? = null,
    val schemaVersion: String? = null,
    val credentialDefinitionId: String? = null,
    val issuerDid: String? = null,
    val autoAcceptCredential: AutoAcceptCredential? = null,
    val comment: String? = null,
)

class CreateOfferOptions
@OptIn(InternalSerializationApi::class)
constructor(
    val connection: ConnectionRecord? = null,
    val credentialDefinitionId: String,
    val attributes: List<CredentialPreviewAttribute>,
    val autoAcceptCredential: AutoAcceptCredential? = null,
    val comment: String? = null,
)

package org.hyperledger.ariesframework.credentials.v2.models

import kotlinx.serialization.InternalSerializationApi
import org.hyperledger.ariesframework.connection.repository.ConnectionRecord
import org.hyperledger.ariesframework.credentials.models.AutoAcceptCredential
import org.hyperledger.ariesframework.credentials.models.CredentialPreviewAttribute

class CreateOfferOptionsV2
@OptIn(InternalSerializationApi::class)
constructor(
    val connection: ConnectionRecord? = null,
    val credentialDefinitionId: String,
    val attributes: List<CredentialPreviewAttribute>,
    val autoAcceptCredential: AutoAcceptCredential? = null,
    val comment: String? = null,
    val format: List<Format>,
)

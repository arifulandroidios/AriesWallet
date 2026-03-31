package org.hyperledger.ariesframework.proofs.models

import kotlinx.serialization.InternalSerializationApi

class RetrievedCredentials {
    @OptIn(InternalSerializationApi::class)
    var requestedAttributes: MutableMap<String, List<RequestedAttribute>> = mutableMapOf()

    @OptIn(InternalSerializationApi::class)
    var requestedPredicates: MutableMap<String, List<RequestedPredicate>> = mutableMapOf()
}

package org.hyperledger.ariesframework.ledger

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi @Serializable
data class IndyResponse(val op: String, val reason: String? = null)

@InternalSerializationApi @Serializable
data class BaseResponse<T>(val op: String, val result: BaseResult<T>)

@InternalSerializationApi @Serializable
data class BaseResult<T>(val type: String, val seqNo: Int? = null, val data: T)

@OptIn(InternalSerializationApi::class)
typealias SchemaResponse = BaseResponse<SchemaData>

@InternalSerializationApi @Serializable
data class SchemaData(val attr_names: List<String>? = null, val name: String, val version: String)

@OptIn(InternalSerializationApi::class)
typealias RevRegDefResponse = BaseResponse<RevRegDefData>

@InternalSerializationApi @Serializable
data class RevRegDefData(
    val id: String,
    val credDefId: String,
    val tag: String,
    val values: RevRegDefValues,
)

@InternalSerializationApi @Serializable
data class RevRegDefValues(
    val issuanceType: String,
    val maxCredNum: Int,
    val tailsHash: String,
    val tailsLocation: String,
    val publicKeys: RevRegDefPublicKeys,
)

@InternalSerializationApi @Serializable
data class RevRegDefPublicKeys(val accumKey: AccumKey)

@InternalSerializationApi @Serializable
data class AccumKey(val z: String)

@OptIn(InternalSerializationApi::class)
typealias RegRegResponse = BaseResponse<RegRegData>

@InternalSerializationApi @Serializable
data class RegRegData(val seqNo: Int, val value: AccumValue, val txnTime: Int)

@InternalSerializationApi @Serializable
data class AccumValue(val accum: String)

@OptIn(InternalSerializationApi::class)
typealias RevRegDeltaResponse = BaseResponse<RevRegDeltaData>

@InternalSerializationApi @Serializable
data class RevRegDeltaData(val value: RevRegDeltaValue)

@InternalSerializationApi @Serializable
data class RevRegDeltaValue(
    val accum_from: RegRegData? = null,
    val accum_to: RegRegData,
    val issued: List<Int>,
    val revoked: List<Int>,
)

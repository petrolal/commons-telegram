package com.petrolal.commons.telegram.domain.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty

@JsonIgnoreProperties(ignoreUnknown = true)
data class TelegramResponseDto(
    @param:JsonProperty("ok")
    @get:JsonProperty("ok")
    @get:JvmName("ok")
    val ok: Boolean = false,

    @param:JsonProperty("result")
    @get:JsonProperty("result")
    val result: TelegramMessageDTO? = null
) {
    fun getOk(): Boolean = ok
}

@JsonIgnoreProperties(ignoreUnknown = true)
data class TelegramMessageDTO(
    @param:JsonProperty("message_id")
    @get:JsonProperty("message_id")
    val messageId: Long? = null,

    @param:JsonProperty("from")
    @get:JsonProperty("from")
    val from: TelegramUserDTO? = null,

    @param:JsonProperty("chat")
    @get:JsonProperty("chat")
    val chat: TelegramChatDTO? = null,

    @param:JsonProperty("text")
    @get:JsonProperty("text")
    val text: String? = null
) {
    fun messageId(): Long? = messageId
    fun from(): TelegramUserDTO? = from
    fun chat(): TelegramChatDTO? = chat
    fun text(): String? = text
}

@JsonIgnoreProperties(ignoreUnknown = true)
data class TelegramUserDTO(
    @param:JsonProperty("id")
    @get:JsonProperty("id")
    val id: Long? = null,

    @param:JsonProperty("is_bot")
    @get:JsonProperty("is_bot")
    val isBot: Boolean = false,

    @param:JsonProperty("first_name")
    @get:JsonProperty("first_name")
    val firstName: String? = null,

    @param:JsonProperty("username")
    @get:JsonProperty("username")
    val username: String? = null
) {
    fun id(): Long? = id
    fun firstName(): String? = firstName
    fun username(): String? = username
}

@JsonIgnoreProperties(ignoreUnknown = true)
data class TelegramChatDTO(
    @param:JsonProperty("id")
    @get:JsonProperty("id")
    val id: Long? = null,

    @param:JsonProperty("first_name")
    @get:JsonProperty("first_name")
    val firstName: String? = null,

    @param:JsonProperty("type")
    @get:JsonProperty("type")
    val type: String? = null
) {
    fun id(): Long? = id
    fun firstName(): String? = firstName
    fun type(): String? = type
}

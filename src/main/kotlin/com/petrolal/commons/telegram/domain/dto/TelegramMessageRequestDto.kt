package com.petrolal.commons.telegram.domain.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class TelegramMessageRequestDto(
    @JsonProperty("chat_id")
    val chatId: String,
    @JsonProperty("text")
    val text: String,
    @JsonProperty("parse_mode")
    val parseMode: String = "Markdown"
)

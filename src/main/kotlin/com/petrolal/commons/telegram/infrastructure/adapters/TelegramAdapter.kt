package com.petrolal.commons.telegram.infrastructure.adapters

import com.petrolal.commons.telegram.application.ports.TelegramSenderPort
import com.petrolal.commons.telegram.config.TelegramProperties
import com.petrolal.commons.telegram.domain.dto.TelegramMessageRequestDto
import com.petrolal.commons.telegram.domain.dto.TelegramResponseDto
import org.springframework.web.client.RestTemplate

class TelegramAdapter @JvmOverloads constructor(
    private val properties: TelegramProperties,
    private val restTemplate: RestTemplate = RestTemplate()
) : TelegramSenderPort {

    override fun sendNotification(text: String): TelegramResponseDto {
        val chatId = properties.chatId
            ?: throw IllegalStateException("Telegram chat-id is not configured (telegram.chat-id)")
        return sendNotification(chatId, text)
    }

    override fun sendNotification(chatId: String, text: String): TelegramResponseDto {
        val telegramDto = TelegramMessageRequestDto(
            chatId = chatId,
            text = text,
            parseMode = "Markdown"
        )
        return sendMessage(telegramDto)
    }

    override fun sendMessage(request: TelegramMessageRequestDto): TelegramResponseDto {
        val botToken = properties.botToken
            ?: throw IllegalStateException("Telegram bot-token is not configured (telegram.bot-token)")
        val url = "https://api.telegram.org/bot$botToken/sendMessage"
        return restTemplate.postForObject(url, request, TelegramResponseDto::class.java)
            ?: TelegramResponseDto(ok = false)
    }
}

package com.petrolal.commons.telegram.application.ports

import com.petrolal.commons.telegram.domain.dto.TelegramMessageRequestDto
import com.petrolal.commons.telegram.domain.dto.TelegramResponseDto

interface TelegramSenderPort {
    fun sendNotification(text: String): TelegramResponseDto
    fun sendNotification(chatId: String, text: String): TelegramResponseDto
    fun sendMessage(request: TelegramMessageRequestDto): TelegramResponseDto
}

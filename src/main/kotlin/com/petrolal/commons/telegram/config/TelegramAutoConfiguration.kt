package com.petrolal.commons.telegram.config

import com.petrolal.commons.telegram.application.ports.TelegramSenderPort
import com.petrolal.commons.telegram.infrastructure.adapters.TelegramAdapter
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean

@AutoConfiguration
@EnableConfigurationProperties(TelegramProperties::class)
class TelegramAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(TelegramSenderPort::class)
    fun telegramSenderPort(properties: TelegramProperties): TelegramSenderPort {
        return TelegramAdapter(properties)
    }
}

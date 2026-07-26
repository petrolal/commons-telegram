package com.petrolal.commons.telegram.config

import com.petrolal.commons.telegram.application.ports.TelegramSenderPort
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.test.context.runner.ApplicationContextRunner

class TelegramAutoConfigurationTest {

    private val contextRunner = ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(TelegramAutoConfiguration::class.java))

    @Test
    fun `should configure TelegramSenderPort bean`() {
        contextRunner
            .withPropertyValues(
                "telegram.bot-token=12345:token",
                "telegram.chat-id=98765"
            )
            .run { context ->
                assertThat(context).hasSingleBean(TelegramSenderPort::class.java)
                assertThat(context).hasSingleBean(TelegramProperties::class.java)
                val properties = context.getBean(TelegramProperties::class.java)
                assertThat(properties.botToken).isEqualTo("12345:token")
                assertThat(properties.chatId).isEqualTo("98765")
            }
    }
}

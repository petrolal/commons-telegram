package com.petrolal.commons.telegram.adapter

import com.petrolal.commons.telegram.config.TelegramProperties
import com.petrolal.commons.telegram.domain.dto.TelegramResponseDto
import com.petrolal.commons.telegram.infrastructure.adapters.TelegramAdapter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.http.HttpMethod
import org.springframework.http.MediaType
import org.springframework.test.web.client.MockRestServiceServer
import org.springframework.test.web.client.match.MockRestRequestMatchers.*
import org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import org.springframework.web.client.RestTemplate

class TelegramAdapterTest {

    private lateinit var restTemplate: RestTemplate
    private lateinit var mockServer: MockRestServiceServer
    private lateinit var properties: TelegramProperties
    private lateinit var adapter: TelegramAdapter

    @BeforeEach
    fun setUp() {
        restTemplate = RestTemplate()
        mockServer = MockRestServiceServer.createServer(restTemplate)
        properties = TelegramProperties().apply {
            botToken = "test-bot-token"
            chatId = "test-chat-id"
        }
        adapter = TelegramAdapter(properties, restTemplate)
    }

    @Test
    fun `should send notification using default chatId`() {
        mockServer.expect(requestTo("https://api.telegram.org/bottest-bot-token/sendMessage"))
            .andExpect(method(HttpMethod.POST))
            .andExpect(jsonPath("$.chat_id").value("test-chat-id"))
            .andExpect(jsonPath("$.text").value("Hello World"))
            .andExpect(jsonPath("$.parse_mode").value("Markdown"))
            .andRespond(withSuccess("""{"ok": true}""", MediaType.APPLICATION_JSON))

        val response: TelegramResponseDto = adapter.sendNotification("Hello World")

        assertThat(response.ok).isTrue()
        mockServer.verify()
    }
}

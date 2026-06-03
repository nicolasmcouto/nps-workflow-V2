package tregu.nps_workflow_V2.config


import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
class OpenAiConfig {

    @Value("\${openai.api.key}")
    private lateinit var apiKey: String

    @Bean
    fun openAiWebClient(): WebClient {

        println("[OPENAI] Conectando com chave: ${apiKey.take(100)}...")

        return WebClient.builder()
            .baseUrl("https://api.openai.com/v1")
            .defaultHeader(
                HttpHeaders.AUTHORIZATION,
                "Bearer $apiKey"
            )
            .defaultHeader(
                HttpHeaders.CONTENT_TYPE,
                MediaType.APPLICATION_JSON_VALUE
            )
            .build()
    }
}
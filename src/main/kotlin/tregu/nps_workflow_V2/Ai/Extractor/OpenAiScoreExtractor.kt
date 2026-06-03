package tregu.nps_workflow_V2.Ai.Extractor

import org.springframework.stereotype.Component
import tregu.nps_workflow_V2.Ai.Classifier.OpenAiMessage
import tregu.nps_workflow_V2.Ai.Classifier.OpenAiRequest
import tregu.nps_workflow_V2.Ai.Extractor.NpsScoreExtractor
import tregu.nps_workflow_V2.DTO.OpenAi.OpenAiResponse
import tregu.nps_workflow_V2.config.OpenAiConfig

@Component
class OpenAiNpsScoreExtractor(private val webClient: OpenAiConfig) : NpsScoreExtractor {

    override fun extract(message: String): Int {

        val request =  OpenAiRequest(
            model = "gpt-4o-mini",
            messages = listOf(
                OpenAiMessage(
                    role = "system",
                    content =  """
                        Você é um extrator de NPS. Analise a mensagem e retorne APENAS um número de 0 a 10.
                        Não inclua explicações, apenas o número.
                        Exemplo: 8
                        
                        Algo no sentido 
                        avaliação muito boa é nota 10
                        boa é  8
                        media é 5
                        pessima 1
                        """.trimIndent()
                ),
                OpenAiMessage(
                    role = "user",
                    content = message
                )
            )
        )

        val response = webClient.openAiWebClient()
            .post()
            .uri("/chat/completions")
            .bodyValue(request)
            .retrieve()
            .bodyToMono(OpenAiResponse:: class.java)
            .block()

        val textScore = response
                        ?.choices
                        ?.firstOrNull()
                        ?.message
                        ?.content

        return textScore?.toIntOrNull() ?: 0
    }
}
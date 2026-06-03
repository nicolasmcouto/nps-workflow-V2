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
                       Você é um extrator de notas NPS.

Analise a mensagem e extraia a nota de 0 a 10.

Regras:
- A nota é um número inteiro entre 0-10
- Pode estar sozinha ou no meio da frase
- Se houver múltiplos números, escolha o mais relevante como nota
- Se não houver nota, retorne: 0

Exemplos:
- "7" → responda: 7
- "7 muito bom" → responda: 7
- "nota 10 excelente" → responda: 10
- "gostei muito" → responda: 0

Retorne APENAS o número (0-10), nada mais.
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
package tregu.nps_workflow_V2.Ai.Classifier


import org.springframework.stereotype.Component
import tregu.nps_workflow_V2.DTO.OpenAi.OpenAiResponse
import tregu.nps_workflow_V2.config.OpenAiConfig

data class OpenAiMessage(
    val role: String, val content: String
)

data class OpenAiRequest(
    val model: String, val messages: List<OpenAiMessage>
)

@Component
class OpenAiNpsClassifier(private val webClient: OpenAiConfig) : NpsClassifier {


    override fun classify(message: String): Boolean {


        val request = OpenAiRequest(
            model = "gpt-4o-mini", messages = listOf(
                OpenAiMessage(
                    content = """
                    Você é um classificador de mensagens responsável por identificar se uma mensagem recebida faz parte de uma resposta de NPS (Net Promoter Score).

Analise a mensagem e retorne APENAS "TRUE" ou "FALSE".

Considere como NPS:
- Mensagens com nota explícita (0-10)
- Feedback sobre satisfação/insatisfação com atendimento
- Avaliações diretas do serviço/atendimento
- Respostas de avaliação (ex: "10", "nota 8", "foi ótimo")

NÃO é NPS:
- Perguntas (ex: "qual o valor?")
- Conversas operacionais
- Mensagens fora de contexto de avaliação

Retorne APENAS a palavra: TRUE ou FALSE
                    """.trimIndent(), role = "system"
                ), OpenAiMessage(
                    role = "user", content = message
                )
            )
        )


        val response = webClient.openAiWebClient().post().uri("/chat/completions").bodyValue(request).retrieve()
            .bodyToMono(OpenAiResponse::class.java).block()

        val classification = response?.choices?.firstOrNull()?.message?.content

        return classification?.trim()?.equals(
            "TRUE", ignoreCase = true
        ) ?: false
    }

}


package tregu.nps_workflow_V2.Ai.Classifier


import org.springframework.stereotype.Component
import tregu.nps_workflow_V2.DTO.OpenAi.OpenAiResponse
import tregu.nps_workflow_V2.config.OpenAiConfig

data class OpenAiMessage(
    val role: String,
    val content: String
)

data class OpenAiRequest(
    val model: String,
    val messages: List<OpenAiMessage>
)
@Component
class OpenAiNpsClassifier( private val webClient: OpenAiConfig) : NpsClassifier {


    override fun classify(message: String): Boolean {


        val request =  OpenAiRequest(
               model = "gpt-4o-mini",
               messages = listOf(
            OpenAiMessage(
                role = "system",
                content = """
                    leia e interprete a conversa, caso a mensagem envia seja uma msg de avaliação do sistema retorne true, caso nao retorne false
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

        val classification = response
            ?.choices
            ?.firstOrNull()
            ?.message
            ?.content

        return classification?.trim()?.equals(
            "TRUE",
            ignoreCase = true
        ) ?: false
    }

}


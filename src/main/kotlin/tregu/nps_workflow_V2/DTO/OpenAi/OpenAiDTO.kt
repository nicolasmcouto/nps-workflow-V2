package tregu.nps_workflow_V2.DTO.OpenAi

data class OpenAiResponse(val choices: List<Choices>)

data class Choices(val message: Messages)

data class Messages(val content: String)


package tregu.nps_workflow_V2.Service

import org.springframework.stereotype.Service
import tregu.nps_workflow_V2.Ai.Classifier.NpsClassifier
import tregu.nps_workflow_V2.Ai.Classifier.OpenAiNpsClassifier
import tregu.nps_workflow_V2.Ai.Extractor.NpsScoreExtractor
import tregu.nps_workflow_V2.Ai.Extractor.OpenAiNpsScoreExtractor
import tregu.nps_workflow_V2.DTO.Nps.NpsResponseDTO

@Service
class NpsAnalysisService(
    private val classifier: OpenAiNpsClassifier,
    private val scoreExtractor: OpenAiNpsScoreExtractor
) {

    fun analyze(message: String): NpsResponseDTO {

        val isNps = classifier.classify(message)

        if (!isNps) {
            return NpsResponseDTO(false, null)
        }

        val score = scoreExtractor.extract(message)

        return NpsResponseDTO(true, score)
    }
}
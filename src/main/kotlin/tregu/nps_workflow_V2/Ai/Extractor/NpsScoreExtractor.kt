package tregu.nps_workflow_V2.Ai.Extractor

interface NpsScoreExtractor {

    fun extract(message: String): Int
}
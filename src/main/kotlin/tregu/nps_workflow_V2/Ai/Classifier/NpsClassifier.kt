package tregu.nps_workflow_V2.Ai.Classifier

interface NpsClassifier {
    fun classify(
        message: String
    ): Boolean
}
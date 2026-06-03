package tregu.nps_workflow_V2.Controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tregu.nps_workflow_V2.DTO.Nps.NpsRequestDTO
import tregu.nps_workflow_V2.DTO.Nps.NpsResponseDTO
import tregu.nps_workflow_V2.Service.NpsAnalysisService

@RestController
@RequestMapping("/api/nps")
class NpsWorkflowController(private val npsAnalysisService: NpsAnalysisService) {
    @PostMapping("/analyze")
    fun analyzeNps(@RequestBody request: NpsRequestDTO): ResponseEntity<NpsResponseDTO>{
        val response = npsAnalysisService.analyze(request.message)
        return ResponseEntity.ok(response)  // 200 OK
    }
}
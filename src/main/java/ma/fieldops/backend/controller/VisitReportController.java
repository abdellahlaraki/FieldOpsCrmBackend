package ma.fieldops.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.VisitReportRequest;
import ma.fieldops.backend.dto.VisitReportResponse;
import ma.fieldops.backend.service.VisitReportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VisitReportController {
    private final VisitReportService visitReportService;

    @PostMapping("/visits/{visitId}/report")
    @PreAuthorize("hasRole('SALESPERSON')")
    public ResponseEntity<VisitReportResponse> createVisitReport(@PathVariable Long visitId, @Valid @RequestBody VisitReportRequest request, Authentication authentication){
        VisitReportResponse created= visitReportService.createVisitReport(visitId,request,authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

}

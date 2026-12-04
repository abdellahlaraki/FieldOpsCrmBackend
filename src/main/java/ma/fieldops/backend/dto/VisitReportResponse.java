package ma.fieldops.backend.dto;

import ma.fieldops.backend.enums.AppStatus;
import ma.fieldops.backend.enums.VisitOutcome;

import java.time.Instant;
import java.time.LocalDate;

public record VisitReportResponse(
        Long id,
        Long visitId,
        VisitOutcome outcome,
        String summary,
        String nextStep,
        LocalDate nextActionDate,
        String customerName,
        Instant createdAt,
        AppStatus appointmentStatus
) {
}

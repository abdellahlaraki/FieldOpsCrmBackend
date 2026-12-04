package ma.fieldops.backend.dto;

import ma.fieldops.backend.enums.AppStatus;

import java.time.Instant;

public record VisitResponse(
        Long id,
        Long appointmentId,
        String customerName,
        Instant startedAt,
        Instant endedAt,
        Double startLatitude,
        Double startLongitude,
        Float startAccuracyM,
        AppStatus appointmentStatus
) {
}

package ma.fieldops.backend.dto;

import ma.fieldops.backend.enums.AppStatus;

import java.time.Instant;

public record AppointmentResponse(
        Long id,
        Instant scheduledAt,
        AppStatus status,
        String notes,
        String custumerName,
        String customerAddress,
        String assignedToName,
        String createdBy
) {
}

package ma.fieldops.backend.dto;


import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;

public record StartVisitRequest(
        @DecimalMin(value = "-90.0", message = "La latitude doit etre entre -90 et 90")
        @DecimalMax(value = "90.0", message = "La latitude doit etre entre -90 et 90")
        Double latitude,

        @DecimalMin(value = "-180.0", message = "La longitude doit etre entre -180 et 180")
        @DecimalMax(value = "180.0", message = "La longitude doit etre entre -180 et 180")
        Double longitude,
        @PositiveOrZero(message = "La precision doit etre positive")
        Float accuracyMeters
) {
}

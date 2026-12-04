package ma.fieldops.backend.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ma.fieldops.backend.enums.VisitOutcome;

import java.time.LocalDate;

public record VisitReportRequest(
        @NotNull(message = "Le resultat de la visite est obligatoire")
        VisitOutcome outcome,
        @Size(max = 2000, message = "Le resume ne doit pas depasser 2000 caracteres")
        String summary,
        @Size(max = 255, message = "La prochaine etape ne doit pas depasser 255 caracteres")
        String nextStep,
        @FutureOrPresent(message = "La date de la prochaine action ne peut pas etre dans le passe")
        LocalDate nextActionDate
) {
}

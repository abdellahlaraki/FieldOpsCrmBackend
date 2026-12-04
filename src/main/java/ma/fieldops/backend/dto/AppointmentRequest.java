package ma.fieldops.backend.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.Instant;

public record AppointmentRequest(
        @NotNull(message = "le commercial est obligatoire")
        Long assignedTo,
        @NotNull(message = "le client est obligatoire")
        Long customerId,
        @NotNull(message = "la date est obligatoire")
        @Future(message = "la date doit etre dans le futur")
        Instant scheduledAt,
        @Size(max = 1000,message = "Les notes ne doivent pas depasser 1000 caracteres")
        String notes
) {
}

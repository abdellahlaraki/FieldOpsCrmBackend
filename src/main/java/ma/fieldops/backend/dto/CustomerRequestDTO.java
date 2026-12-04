package ma.fieldops.backend.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerRequestDTO {
    @NotBlank(message = "le nom est obligatoire")
    @Size(max = 200, message = "Le nom ne doit pas depasser 200 caracteres")
    private String name;
    @NotBlank(message = "le type est obligatoire")
    @Size(max = 50, message = "Le type ne doit pas depasser 50 caracteres")
    private String type;
    @NotBlank(message = "l'adresse est obligatoire")
    @Size(max = 255, message = "L'adresse ne doit pas depasser 255 caracteres")

    private String address;
    @NotBlank(message = "letelephone  est obligatoire")
    @Size(max = 30, message = "Le telephone ne doit pas depasser 30 caracteres")
    private String phone;
    @NotBlank(message = "la ville est obligatoire")
    @Size(max = 100, message = "La ville ne doit pas depasser 100 caracteres")
    private String city;
    @NotBlank(message = "Le nom du contact est obligatoire")
    @Size(max = 150, message = "Le nom du contact ne doit pas depasser 150 caracteres")
    private String contactName;
    @DecimalMin(value = "-90.0", message = "La latitude doit etre entre -90 et 90")
    @DecimalMax(value = "90.0", message = "La latitude doit etre entre -90 et 90")
    private Double latitude;
    @DecimalMin(value = "-180.0", message = "La longitude doit etre entre -180 et 180")
    @DecimalMax(value = "180.0", message = "La longitude doit etre entre -180 et 180")
    private Double longitude;
}

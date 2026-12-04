package ma.fieldops.backend.dto;

public record CustomerResponse(
        Long id,
        String name,
        String type,
        String address,
        String phone,
        String city,
        String contactName,
        Double latitude,
        Double longitude
) {
}

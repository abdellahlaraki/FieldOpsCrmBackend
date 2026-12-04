package ma.fieldops.backend.mapper;

import ma.fieldops.backend.dto.AppointmentResponse;
import ma.fieldops.backend.entity.Appointment;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    public AppointmentResponse toResponse(Appointment appointment){
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getScheduledAt(),
                appointment.getStatus(),
                appointment.getNotes(),
                appointment.getCustomer().getName(),
                appointment.getCustomer().getAddress(),
                appointment.getAssignedTo().getFullName(),
                appointment.getCreatedBy().getFullName()
        );
    }
}

package ma.fieldops.backend.service;

import ma.fieldops.backend.dto.AppointmentRequest;
import ma.fieldops.backend.dto.AppointmentResponse;
import ma.fieldops.backend.entity.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {
    AppointmentResponse createAppointment(AppointmentRequest request,String managerUsername);
    List<AppointmentResponse> myAgenda(String username, LocalDate date);
}

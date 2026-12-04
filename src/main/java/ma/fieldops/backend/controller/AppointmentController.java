package ma.fieldops.backend.controller;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.AppointmentRequest;
import ma.fieldops.backend.dto.AppointmentResponse;
import ma.fieldops.backend.service.AppointmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@EnableMethodSecurity
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<AppointmentResponse> createAppointment(@Valid @RequestBody AppointmentRequest request, Authentication authentication){
        AppointmentResponse appointment=appointmentService.createAppointment(request,authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(appointment);
    }


    @GetMapping("/me")
    @PreAuthorize("hasRole('SALESPERSON')")
    public List<AppointmentResponse> myAgenda(Authentication authentication, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate date){
        return appointmentService.myAgenda(authentication.getName(),date);
    }
}

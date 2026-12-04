package ma.fieldops.backend.service;

import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.AppointmentRequest;
import ma.fieldops.backend.dto.AppointmentResponse;
import ma.fieldops.backend.entity.Appointment;
import ma.fieldops.backend.entity.Customer;
import ma.fieldops.backend.entity.User;
import ma.fieldops.backend.enums.AppStatus;
import ma.fieldops.backend.exception.NotFoundException;
import ma.fieldops.backend.mapper.AppointmentMapper;
import ma.fieldops.backend.repository.AppointmentRepository;
import ma.fieldops.backend.repository.CustomerRepository;
import ma.fieldops.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService{

    private  final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private static final ZoneId ZONE = ZoneId.of("Africa/Casablanca");
    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request, String managerUsername) {
        Customer customer=customerRepository.findById(request.customerId())
                .orElseThrow(()->new NotFoundException("Client introuvable"));
        User assignTo=userRepository.findById(request.assignedTo())
                .orElseThrow(()->new NotFoundException("User introuvable"));
        User createdBy=userRepository.findByUsername(managerUsername)
                .orElseThrow(()->new  NotFoundException("MANAGER introuvable"));
        Appointment appointment= Appointment.builder()
                .assignedTo(assignTo)
                .createdBy(createdBy)
                .customer(customer)
                .notes(request.notes())
                .scheduledAt(request.scheduledAt())
                .status(AppStatus.PLANNED)
                .build();
        Appointment saved=appointmentRepository.save(appointment);

        return appointmentMapper.toResponse(saved);
    }


    @Override
    public List<AppointmentResponse> myAgenda(String username, LocalDate date) {
        Instant from=date.atStartOfDay(ZONE).toInstant();
        Instant to=date.plusDays(1).atStartOfDay(ZONE).toInstant();

        return appointmentRepository.findAgenda(username,from,to)
                .stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }


}

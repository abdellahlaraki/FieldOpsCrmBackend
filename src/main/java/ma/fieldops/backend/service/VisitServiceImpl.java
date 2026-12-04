package ma.fieldops.backend.service;

import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.StartVisitRequest;
import ma.fieldops.backend.dto.VisitResponse;
import ma.fieldops.backend.entity.Appointment;
import ma.fieldops.backend.entity.Visit;
import ma.fieldops.backend.enums.AppStatus;
import ma.fieldops.backend.exception.BadRequestException;
import ma.fieldops.backend.exception.ConflictException;
import ma.fieldops.backend.exception.NotFoundException;
import ma.fieldops.backend.mapper.VisitMapper;
import ma.fieldops.backend.repository.AppointmentRepository;
import ma.fieldops.backend.repository.VisitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;


@Service
@RequiredArgsConstructor
public class VisitServiceImpl implements VisitService{

    private final AppointmentRepository appointmentRepository;
    private final VisitRepository visitRepository;
    private final VisitMapper visitMapper;


    @Override
    @Transactional
    public VisitResponse startVisit(Long appointmentId, StartVisitRequest request, String username) {
        Appointment appointment=appointmentRepository.findByIdAndAssignedToUsername(appointmentId,username)
                .orElseThrow(()->new NotFoundException("Rendez-vous introuvable : " + appointmentId));
        if(appointment.getStatus()!= AppStatus.PLANNED){
            throw new ConflictException("Ce rendez-vous ne peut pas etre demarre : statut " + appointment.getStatus());
        }
        if(visitRepository.existsByAppointmentId(appointmentId)){
            throw new ConflictException("Une visite existe deja pour ce rendez-vous");
        }
        boolean hasLatitude = request != null && request.latitude() != null;
        boolean hasLongitude = request != null && request.longitude() != null;

        if (hasLatitude != hasLongitude) {
            throw new BadRequestException("La latitude et la longitude doivent etre fournies ensemble");
        }
        Instant now = Instant.now();

        Visit visit = Visit.builder()
                .appointment(appointment)
                .startedAt(now)
                .build();

        if (hasLatitude) {
            visit.setStartLatitude(request.latitude());
            visit.setStartLongitude(request.longitude());
            visit.setStartAccuracyM(request.accuracyMeters());
            visit.setLocationAt(now);
        }
        appointment.setStatus(AppStatus.IN_PROGRESS);

        Visit saved = visitRepository.save(visit);
        return visitMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public VisitResponse endVisit(Long visitId, String username) {
        Visit visit=visitRepository
                .findByIdAndAppointmentAssignedToUsername(visitId,username)
                .orElseThrow(
                        ()->new NotFoundException("cette visite n'exist pas")
                );
        if(visit.getEndedAt()!=null){
            throw new ConflictException("Cette visite est deja terminee");
        }
        Instant now=Instant.now();
        visit.setEndedAt(now);
        return visitMapper.toResponse(visit);
    }


}

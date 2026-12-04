package ma.fieldops.backend.mapper;

import ma.fieldops.backend.dto.VisitResponse;
import ma.fieldops.backend.entity.Visit;
import org.springframework.stereotype.Component;

@Component
public class VisitMapper {

    public VisitResponse toResponse(Visit visit){
        return new VisitResponse(
                visit.getId(),
                visit.getAppointment().getId(),
                visit.getAppointment().getCustomer().getName(),
                visit.getStartedAt(),
                visit.getEndedAt(),
                visit.getStartLatitude(),
                visit.getStartLongitude(),
                visit.getStartAccuracyM(),
                visit.getAppointment().getStatus()
        );
    }
}

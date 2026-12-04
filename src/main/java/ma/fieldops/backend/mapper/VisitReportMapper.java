package ma.fieldops.backend.mapper;

import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.VisitReportResponse;
import ma.fieldops.backend.entity.VisitReport;
import ma.fieldops.backend.enums.AppStatus;
import ma.fieldops.backend.enums.VisitOutcome;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class VisitReportMapper {


    public VisitReportResponse toResponse(VisitReport visitReport){
        return new VisitReportResponse(
                visitReport.getId(),
                visitReport.getVisit().getId(),
                visitReport.getOutcome(),
                visitReport.getSummary(),
                visitReport.getNextStep(),
                visitReport.getNextActionDate(),
                visitReport.getVisit().getAppointment().getCustomer().getName(),
                visitReport.getCreatedAt(),
                visitReport.getVisit().getAppointment().getStatus()
        );
    }
}
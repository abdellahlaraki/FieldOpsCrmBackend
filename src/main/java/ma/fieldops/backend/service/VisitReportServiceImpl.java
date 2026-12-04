package ma.fieldops.backend.service;

import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.VisitReportRequest;
import ma.fieldops.backend.dto.VisitReportResponse;
import ma.fieldops.backend.entity.Visit;
import ma.fieldops.backend.entity.VisitReport;
import ma.fieldops.backend.enums.AppStatus;
import ma.fieldops.backend.exception.BadRequestException;
import ma.fieldops.backend.exception.ConflictException;
import ma.fieldops.backend.exception.NotFoundException;
import ma.fieldops.backend.mapper.VisitReportMapper;
import ma.fieldops.backend.repository.VisitReportRepository;
import ma.fieldops.backend.repository.VisitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class VisitReportServiceImpl implements VisitReportService{
    private final VisitRepository visitRepository;
    private final VisitReportRepository visitReportRepository;
    private final VisitReportMapper visitReportMapper;

    @Override
    @Transactional
    public VisitReportResponse createVisitReport(Long visitId, VisitReportRequest request, String username) {
        Visit visit=visitRepository
                .findByIdAndAppointmentAssignedToUsername(visitId,username)
                .orElseThrow(()->new NotFoundException("Visite introuvable : " + visitId));
        if(visit.getEndedAt()==null){
            throw new ConflictException("La visite n'est pas encore terminee");
        }
        if(visitReportRepository.existsByVisitId(visitId)){
            throw new ConflictException("Un compte rendu existe deja pour cette visite");
        }
        if (request.nextActionDate() != null
                && (request.nextStep() == null || request.nextStep().isBlank())) {
            throw new BadRequestException("Une date de rappel exige une prochaine etape");
        }
        VisitReport report=VisitReport.builder()
                .visit(visit).outcome(request.outcome())
                .summary(request.summary()).nextActionDate(request.nextActionDate())
                .nextStep(request.nextStep())
                .build();
        visit.getAppointment().setStatus(AppStatus.DONE);
        return visitReportMapper.toResponse(visitReportRepository.save(report));
    }

    @Override
    public VisitReportResponse getVisitReport(Long visitId) {
        return null;
    }
}

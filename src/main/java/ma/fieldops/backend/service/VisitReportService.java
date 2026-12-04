package ma.fieldops.backend.service;

import ma.fieldops.backend.dto.VisitReportRequest;
import ma.fieldops.backend.dto.VisitReportResponse;

public interface VisitReportService {
    VisitReportResponse createVisitReport(Long visitId,VisitReportRequest request,String username);
    VisitReportResponse getVisitReport(Long visitId);
}

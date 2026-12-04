package ma.fieldops.backend.service;


import ma.fieldops.backend.dto.StartVisitRequest;
import ma.fieldops.backend.dto.VisitResponse;

public interface VisitService {
    VisitResponse startVisit(Long appointmentId, StartVisitRequest request,String username);
    VisitResponse endVisit(Long visitId,String username);
}

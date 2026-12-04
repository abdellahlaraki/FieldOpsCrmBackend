package ma.fieldops.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.StartVisitRequest;
import ma.fieldops.backend.dto.VisitResponse;
import ma.fieldops.backend.service.VisitService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api")
public class VisitController {
    private final VisitService visitService;

    @PostMapping("/appointments/{appointmentId}/visit")
    @PreAuthorize("hasRole('SALESPERSON')")
    public ResponseEntity<VisitResponse> startVisit(@Valid @RequestBody(required = false) StartVisitRequest request, @PathVariable Long appointmentId, Authentication auth){
        VisitResponse started=visitService.startVisit(appointmentId,request,auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(started);
    }

    @PatchMapping("/visits/{visiteId}/end")
    @PreAuthorize("hasRole('SALESPERSON')")
    public VisitResponse endVisit(@PathVariable Long visiteId,Authentication authentication){
        VisitResponse ended=visitService.endVisit(visiteId, authentication.getName());
        return ended;
    }
}
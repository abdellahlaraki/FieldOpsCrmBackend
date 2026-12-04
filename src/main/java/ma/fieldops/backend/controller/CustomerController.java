package ma.fieldops.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.fieldops.backend.dto.CustomerRequestDTO;
import ma.fieldops.backend.dto.CustomerResponse;
import ma.fieldops.backend.dto.PageResponse;
import ma.fieldops.backend.service.CustomerService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@EnableMethodSecurity
public class CustomerController {
    private final CustomerService customerService;

    /*@GetMapping("")
    public PageResponse<CustomerResponse> customers(@PageableDefault(size = 20, sort = "name") Pageable pageable){
        return customerService.customers(pageable);
    }*/

    @GetMapping("")
    @PreAuthorize("hasRole('MANAGER')")
    public PageResponse<CustomerResponse> customers(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 20, sort = "name") Pageable pageable) {
            return customerService.customers(search, pageable);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public CustomerResponse getCustomer(@PathVariable Long id){
        return customerService.customerById(id);
    }

    @PostMapping("")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequestDTO request){
        CustomerResponse created= customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public CustomerResponse updateCustomer(@Valid @RequestBody CustomerRequestDTO request,@PathVariable Long id){
        return customerService.updateCustomer(request,id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable Long id){
        customerService.deleteCustomerById(id);
        return ResponseEntity.ok(Map.of("message", "Le client a été supprimé."));
    }
}
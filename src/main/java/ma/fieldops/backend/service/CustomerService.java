package ma.fieldops.backend.service;

import ma.fieldops.backend.dto.CustomerRequestDTO;
import ma.fieldops.backend.dto.CustomerResponse;
import ma.fieldops.backend.dto.PageResponse;
import ma.fieldops.backend.entity.Customer;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    PageResponse<CustomerResponse> customers(Pageable pageable);
    CustomerResponse customerById(Long id);
    CustomerResponse createCustomer(CustomerRequestDTO customerRequestDTO);
    CustomerResponse updateCustomer(CustomerRequestDTO customerRequestDTO,Long id);
    void deleteCustomerById(Long id);
    PageResponse<CustomerResponse> customers(String search, Pageable pageable);
}
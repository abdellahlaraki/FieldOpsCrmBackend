package ma.fieldops.backend.mapper;

import ma.fieldops.backend.dto.CustomerResponse;
import ma.fieldops.backend.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerResponse toCustomerResponse(Customer customer){
        return new CustomerResponse(
          customer.getId(),
          customer.getName(),
          customer.getType(),
          customer.getAddress(),
          customer.getPhone(),
          customer.getCity(),
          customer.getContactName(),
          customer.getLatitude(),
          customer.getLongitude()
        );
    }
}
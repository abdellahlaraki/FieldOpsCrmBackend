package ma.fieldops.backend.service;

import ma.fieldops.backend.dto.CustomerRequestDTO;
import ma.fieldops.backend.dto.CustomerResponse;
import ma.fieldops.backend.dto.PageResponse;
import ma.fieldops.backend.entity.Customer;
import ma.fieldops.backend.exception.NotFoundException;
import ma.fieldops.backend.mapper.CustomerMapper;
import ma.fieldops.backend.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository,CustomerMapper customerMapper){
        this.customerRepository=customerRepository;
        this.customerMapper=customerMapper;
    }

    @Override
    public PageResponse<CustomerResponse> customers(Pageable pageable) {
        Page<CustomerResponse> page=customerRepository.findAll(pageable)
                .map(customerMapper::toCustomerResponse);
        return PageResponse.from(page);

    }

    @Override
    public CustomerResponse customerById(Long id) {
        return customerMapper.toCustomerResponse(findOrThrow(id));
    }

    @Override
    public CustomerResponse createCustomer(CustomerRequestDTO requestDTO) {
        Customer customer=new Customer();
        customer.setName(requestDTO.getName());
        customer.setAddress(requestDTO.getAddress());
        customer.setCity(requestDTO.getCity());
        customer.setPhone(requestDTO.getPhone());
        customer.setType(requestDTO.getType());
        customer.setContactName(requestDTO.getContactName());
        customer.setLatitude(requestDTO.getLatitude());
        customer.setLongitude(requestDTO.getLongitude());
        customerRepository.save(customer);
        return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public CustomerResponse updateCustomer(CustomerRequestDTO requestDTO,Long id) {
        Customer customer=findOrThrow(id);
        customer.setName(requestDTO.getName());
        customer.setAddress(requestDTO.getAddress());
        customer.setCity(requestDTO.getCity());
        customer.setPhone(requestDTO.getPhone());
        customer.setType(requestDTO.getType());
        customer.setContactName(requestDTO.getContactName());
        customer.setLatitude(requestDTO.getLatitude());
        customer.setLongitude(requestDTO.getLongitude());
        customerRepository.save(customer);
        return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public void deleteCustomerById(Long id) {
        Customer customer=findOrThrow(id);

        customerRepository.delete(customer);
    }

    @Override
    public PageResponse<CustomerResponse> customers(String search, Pageable pageable) {
        Page<Customer> customers;

        if (search == null || search.isBlank()) {
            customers = customerRepository.findAll(pageable);
        } else {
            customers = customerRepository.findByNameContainingIgnoreCase(search.trim(), pageable);
        }

        return PageResponse.from(customers.map(customerMapper::toCustomerResponse));
    }



    public Customer findOrThrow(Long id){
        return customerRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Client introuvable :"+id));
    }


}
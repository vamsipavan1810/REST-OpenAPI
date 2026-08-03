package springboot_project.service;

import lombok.RequiredArgsConstructor;
import springboot_project.dto.CustomerCreateRequest;
import springboot_project.dto.CustomerResponse;
import springboot_project.dto.CustomerUpdateRequest;
import springboot_project.entity.Customer;
import springboot_project.exception.ResourceNotFoundException;
import springboot_project.mapper.CustomerMapper;
import springboot_project.repository.CustomerRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
	
	private final CustomerRepository repository;
	
	public CustomerResponse createCustomer(CustomerCreateRequest request) {
		Customer customer = CustomerMapper.toEntity(request);
		return CustomerMapper.toResponse(repository.save(customer));
	}
	
	public CustomerResponse getCustomerById(Long id) {
		Customer customer = repository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
		
		return CustomerMapper.toResponse(customer);
	}
	
	public CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request) {
		Customer customer = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
		
		customer.setCustomerName(request.customerName());
		customer.setEmail(request.email());
		customer.setPhone(request.phone());
		customer.setCity(request.city());
		
		repository.save(customer);
		
	    return CustomerMapper.toResponse(customer);
	}
	
	public void deleteCustomer(Long id) {
	    Customer customer = repository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
	    
	    repository.delete(customer);
	}
	
	public Page<CustomerResponse> getAllCustomers(int page, int size, String sortBy) {
	    Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
	    
	    return repository.findAll(pageable).map(CustomerMapper::toResponse);
	}
	
	public Page<CustomerResponse> searchCustomers(String keyword, int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		
		return repository.findByCustomerNameContainingIgnoreCase(keyword, pageable)
				.map(CustomerMapper::toResponse);
	}
}
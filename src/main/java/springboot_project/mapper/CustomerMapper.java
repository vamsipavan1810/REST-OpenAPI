package springboot_project.mapper;

import springboot_project.dto.CustomerCreateRequest;
import springboot_project.dto.CustomerResponse;
import springboot_project.entity.Customer;

public class CustomerMapper {
	public static Customer toEntity(CustomerCreateRequest request) {
		return Customer.builder()
				.customerName(request.customerName())
				.email(request.email())
				.phone(request.phone())
				.city(request.city())
				.build();
	}
	
	public static CustomerResponse toResponse(Customer customer) {
    	return new CustomerResponse(
				customer.getCustomerId(),
				customer.getCustomerName(),
				customer.getEmail(),
				customer.getPhone(),
				customer.getCity()
    	);
	}
}
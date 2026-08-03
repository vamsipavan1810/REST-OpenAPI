package springboot_project.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import springboot_project.dto.CustomerCreateRequest;
import springboot_project.dto.CustomerResponse;
import springboot_project.dto.CustomerUpdateRequest;
import springboot_project.service.CustomerService;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/customers")
@Tag(name = "Customer Management", description = "APIs for customer operations")
@RequiredArgsConstructor
public class CustomerController {
    
	private final CustomerService service;
	
	@PostMapping
	@Operation(summary = "Create Customer", description = "Creates a new customer")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Customer created"),
		@ApiResponse(responseCode = "400", description = "Invalid input")
	})
	public CustomerResponse createCustomer(@Valid @RequestBody CustomerCreateRequest request) {
		return service.createCustomer(request);
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "Get Customer By Id", description = "Fetch customer details using customer id")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Customer found"),
		@ApiResponse(responseCode = "404", description = "Customer not found"),
		@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	public CustomerResponse getCustomer(@PathVariable Long id) {
		return service.getCustomerById(id);
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Update Customer")
	public CustomerResponse updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerUpdateRequest request) {
		return service.updateCustomer(id, request);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete Customer")
	public String deleteCustomer(@PathVariable Long id) {
		service.deleteCustomer(id);
		return "Customer deleted successfully";
	}
	
	@GetMapping
	@Operation(summary = "Get All Customers", description = "Returns paginated customer list")
	public Page<CustomerResponse> getAllCustomers(
		    @RequestParam(defaultValue = "0")
		    int page,
		    @RequestParam(defaultValue = "5")
		    int size,
		    @RequestParam(defaultValue = "customerId")
		    String sortBy) {
		return service.getAllCustomers(page, size, sortBy);
	}
	
	@GetMapping("/search")
	@Operation(summary = "Search Customers", description = "Search customer by name")
	public Page<CustomerResponse> searchCustomers(
			@RequestParam
			String keyword,
			@RequestParam(defaultValue = "0")
			int page,
			@RequestParam(defaultValue = "5")
			int size) {
		return service.searchCustomers(keyword, page, size);
	}
	
	@GetMapping("/test")
	public String test() {
	    return "Success";
	}
}
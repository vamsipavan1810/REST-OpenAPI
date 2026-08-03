package springboot_project.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for creating customer")
public record CustomerCreateRequest(
	
	@Schema(description = "Customer name", example = "Vamsi")
	String customerName,
	
	@Schema(description = "Customer email", example = "vamsi@gmail.com")
	String email,
	
	@Schema(description = "Phone number", example = "9876543210")
	String phone,
	
	@Schema(description = "City", example = "Hyderabad")
	String city
) {
}
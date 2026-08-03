package springboot_project.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Customer response object")
public record CustomerResponse(
	
	@Schema(description = "Customer id", example = "1")
	Long customerId,
	
	@Schema(description = "Customer name", example = "Vamsi")
	String customerName,
	
	@Schema(description = "Customer email", example = "vamsi@gmail.com")
	String email,
	
	@Schema(description = "Phone number", example = "9876543210")
	String phone,
	
	@Schema(description = "Customer city", example = "Hyderabad")
	String city
) {
}
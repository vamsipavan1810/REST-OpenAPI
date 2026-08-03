package springboot_project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerUpdateRequest(
		
		@NotBlank
		String customerName,
		
		@Email
		String email,
		
		String phone,
		
		String city
) {
}

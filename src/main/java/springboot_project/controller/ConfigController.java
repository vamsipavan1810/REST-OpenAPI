package springboot_project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot_project.config.ShopProperties;

@RestController
@RequestMapping("/config")
public class ConfigController {
	
	private final ShopProperties shopProperties;
	
	@GetMapping
	public ShopProperties getConfig() {
		return shopProperties;
	}
	
	public ConfigController(ShopProperties shopProperties) {
		this.shopProperties = shopProperties;
	}
}
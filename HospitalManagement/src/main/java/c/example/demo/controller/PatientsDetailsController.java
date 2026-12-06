package c.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import c.example.demo.service.PatientsDetailsService;

@RestController
public class PatientsDetailsController {
	
	@GetMapping("/dummy")
	public List<Object> getDummy(){
		return PatientsDetailsService.getDummy();
	}
	
}



package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.example.demo.entity.EmpEntity;

import com.example.demo.entity.EmpServiceEntity;

import com.example.demo.service.EmpService;

import com.example.demo.service.EmpWorkService;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class EmpController {
	
	@Autowired
	EmpService empService;
	
	@Autowired
	EmpWorkService empWorkService;
	
	@GetMapping("/home")
	public String home() {
		
		return "Welcome to SpringBoot!";
		
	}
	
	@GetMapping("/get")
	public List<EmpEntity> getEmployee(){
		
		return empService.getEmployee();
		
	}
	
	@GetMapping("/about")
	public String about() {
		
		return "Welcome to About page!";
		
	}
	
	@GetMapping("/service")
	public List<EmpServiceEntity> getWork(){
		
		return empWorkService.getWork();
		
	}
	
	@PostMapping("/add")
	public String addEmployee(@RequestBody EmpEntity request) {
		
		return empService.addEmployee(request);
	}
	
	@PutMapping("/update")
	public String updateEmp(@RequestBody EmpEntity request) {
		return empService.updateEmployee(request);
	}
	
	@DeleteMapping("/delete")
	public String deleteEmp(@RequestBody EmpEntity request) {
		return empService.deleteEmployee(request);
	}

}

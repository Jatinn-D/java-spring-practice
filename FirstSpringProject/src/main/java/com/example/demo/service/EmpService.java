package com.example.demo.service;

import com.example.demo.entity.EmpEntity;

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Service;



@Service
public class EmpService {
	
	public List<EmpEntity> getEmployee(){
		
		List<EmpEntity> empList = new ArrayList<>();
		
		for(int i = 0; i<10; i++) {
			
			EmpEntity emp = new EmpEntity();
			
			emp.setId(i);
			
			emp.setName("Ram" + i);
			
			emp.setRole("Manager" + i);
			
			emp.setSalary(10 + i);
			
			empList.add(emp);
			
		}
		
		return empList;
		
	}

	public String addEmployee(EmpEntity request) {
		
			System.out.println("Recieved id is:" + request.getId());
			
			if(request.getId() == 76) {
				
				return "Added Successfully ✅";	
			} else {
				
				return "Invalid user id ❌";
			}
			
	}

	public String updateEmployee(EmpEntity request) {
		
		System.out.println("recieved request is:" + request.getName());
		
		return "Updated Successfully ✅";
	}

	public String deleteEmployee(EmpEntity request) {
		// TODO Auto-generated method stub
		return null;
	}
	

}

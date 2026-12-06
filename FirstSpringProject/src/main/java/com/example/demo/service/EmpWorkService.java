package com.example.demo.service;

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.EmpServiceEntity;

@Service
public class EmpWorkService {
	
	public List<EmpServiceEntity> getWork(){
		
		List<EmpServiceEntity> workList = new ArrayList<>();
		
		for(int i=0; i<5; i++) {
			
			EmpServiceEntity work = new EmpServiceEntity();
			
			work.setTitle("Web Development" + i);
			
			work.setContent("We provide a wide range of work" + i );
			
			workList.add(work);
		}
		
		return workList;
		
	}
	
}

package com.sb.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.StudentDetails;
import com.sb.repository.StudentDetailsRepo;
import com.sb.service.StudentDetailsService;
@Service
public class StudentDetailsServiceImpl  implements StudentDetailsService{
	@Autowired
	private StudentDetailsRepo repo;

	@Override
	public void studentRegistration(StudentDetails student) {
		repo.save(student);
	
		
	}
	public StudentDetails findByEmail(String email) {
	    return repo.findByEmail(email);
	}

}

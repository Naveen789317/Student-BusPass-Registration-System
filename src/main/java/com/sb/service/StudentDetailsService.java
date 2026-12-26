package com.sb.service;

import com.sb.entity.StudentDetails;

public interface StudentDetailsService {
	
	public void studentRegistration( StudentDetails student);
	public StudentDetails findByEmail(String email);

}

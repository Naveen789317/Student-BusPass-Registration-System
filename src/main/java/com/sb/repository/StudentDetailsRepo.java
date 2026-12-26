package com.sb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.StudentDetails;

public interface StudentDetailsRepo  extends JpaRepository<StudentDetails, Integer>{
	StudentDetails findByEmail(String email);

}

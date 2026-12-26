package com.sb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.PassApplication;

public interface PassApplicationRepo  extends JpaRepository<PassApplication, String>{
	PassApplication findByEmail(String email);

}

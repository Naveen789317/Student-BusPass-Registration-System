package com.sb.service;

import java.util.List;

import com.sb.entity.PassApplication;

public interface PassApplicationService {
	
	public void saveApplication(PassApplication application);
	public PassApplication findByEmail(String email);
	public List<PassApplication> getAllApplications();
	public PassApplication findByUsn(String usn);
	public void deleteByUsn(String usn);

}

package com.sb.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sb.entity.PassApplication;
import com.sb.repository.PassApplicationRepo;
import com.sb.service.PassApplicationService;
@Service
public class PassApplicationServiceImpl implements PassApplicationService {
	@Autowired
	private PassApplicationRepo repo;

	@Override
	public void saveApplication(PassApplication application) {
		repo.save(application);
		
		
	}

	@Override
	public PassApplication findByEmail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public List<PassApplication> getAllApplications() {
		return repo.findAll();
	}

	@Override
	public PassApplication findByUsn(String usn) {
		return repo.findById(usn).orElse(null);
	}

	@Override
	public void deleteByUsn(String usn) {
		repo.deleteById(usn);
		
		
	}

}

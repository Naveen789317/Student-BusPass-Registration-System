package com.sb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Announcement;

public interface AnnouncementRepo extends JpaRepository<Announcement, Integer> {
	Announcement findTopByOrderByIdDesc();

}

package com.sb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class PassApplication {
	@Id
	private String usn;
	@Column(nullable = false)
	private String name;
	private String collegeName;
	@Column(unique = true)
	private long adhaarNumber;
	private long phone;
	@Column(unique = true)
	private String email;
	private String  fatherName;
	private String motherName;
	@Column(nullable = false)
	private  String fromLocation;
	private String via1;
	private String via2;
	@Column(nullable = false)
	private String toLocation;
	@Column(nullable = false)
	private String photoUrl;
	private String collegefeeUrl;
	@Column(nullable = false, columnDefinition = "double default 1560")
	private double fee = 1560;
	@Column(nullable = false)
	private String status = "PENDING";
	private String validFrom;
	private String validTo;
	private String rejectionReason;
	
	

}

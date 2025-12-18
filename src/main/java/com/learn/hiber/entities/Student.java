package com.learn.hiber.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.FetchType;
import jakarta.persistence.CascadeType;

import java.util.List;
import java.util.ArrayList;
@Entity
@Table(name="student")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long StudentId;

	@Column(name="student_name",length=100)
	private String name;
	
	@Column(name="phone_number",length=10,unique=true)
	private String phone;
	
	@Column(name="student_college",length=200,nullable=true)
	private String collage;
	
	@Column(name="father_name",length=200,nullable=false)
	private String fatherName;
	
	@Column(nullable=false)
	private boolean active = true;
	
	@OneToMany(mappedBy="student",fetch=FetchType.LAZY,cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Certificate> certificate = new ArrayList<>(); 
	
	@Lob
	private String abpot;
	
	public List<Certificate> getCertificate() {
		return certificate;
	}

	public void setCertificate(List<Certificate> certificate) {
		this.certificate = certificate;
	}

	public void addCertificate(Certificate certificate) {
	    this.certificate.add(certificate);
	}
	  
	public long getStudentId() {
		return StudentId;
	}

	public void setStudentId(long studentId) {
		StudentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getCollage() {
		return collage;
	}

	public void setCollage(String collage) {
		this.collage = collage;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getAbpot() {
		return abpot;
	}

	public void setAbpot(String abpot) {
		this.abpot = abpot;
	}

	
	
}

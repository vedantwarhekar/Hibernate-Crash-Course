package com.learn.hiber.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table
public class Certificate {
    	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long certificateId;
	
	@Column(nullable=false,length=200)
	private String title;
	
	@Column(nullable=false,length=200)
	private String about;

	@Column(nullable=false,length=200)
	private String link;
	
	@ManyToOne
	@JoinColumn(name="student_id")
	private Student student;

	public long getCertificateId() {
		return certificateId;
	}

	public void setCertificateId(long certificateId) {
		this.certificateId = certificateId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	
}

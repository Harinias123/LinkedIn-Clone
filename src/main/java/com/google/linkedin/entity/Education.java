package com.google.linkedin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Education {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String qualification;
	private String university;
	private double cgpa;
	private String name;
	private int yop;
	
	public Education() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Education(int id, String qualification, String university, double cgpa, String name, int yop) {
		super();
		this.id = id;
		this.qualification = qualification;
		this.university = university;
		this.cgpa = cgpa;
		this.name = name;
		this.yop = yop;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public String getUniversity() {
		return university;
	}
	public void setUniversity(String university) {
		this.university = university;
	}
	public double getCgpa() {
		return cgpa;
	}
	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getYop() {
		return yop;
	}
	public void setYop(int yop) {
		this.yop = yop;
	}

	@ManyToOne
	private User user;

	public Education getUser() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setUser(User u) {
		// TODO Auto-generated method stub
		
	}

}


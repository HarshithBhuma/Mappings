package com.ex;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "department")
public class Department {

	@Id
	@Column(name = "dept_id")
	private int dept_id;

	@Column(name = "college")
	private String college;

	@Column(name = "dept_location")
	private String location;

	@OneToMany(fetch = FetchType.EAGER, targetEntity = Student.class, cascade = CascadeType.ALL)
	@JoinColumn(name = "depstu_id", referencedColumnName = "dept_id")
	private Set student;

	public Set getStudent() {
		return student;
	}

	public void setStudent(Set student) {
		this.student = student;
	}

	public int getDept_id() {
		return dept_id;
	}

	public void setDept_id(int dept_id) {
		this.dept_id = dept_id;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

}

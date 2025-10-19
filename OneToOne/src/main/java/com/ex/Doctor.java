package com.ex;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "doctor")
public class Doctor {

	@Id
	@Column(name = "doc_id")
	private int doc_id;

	@Column(name = "doc_name")
	private String doc_name;

	@Column(name = "doc_age")
	private int doc_age;

	public int getDoc_id() {
		return doc_id;
	}

	public void setDoc_id(int doc_id) {
		this.doc_id = doc_id;
	}

	public String getDoc_name() {
		return doc_name;
	}

	public void setDoc_name(String doc_name) {
		this.doc_name = doc_name;
	}

	public int getDoc_age() {
		return doc_age;
	}

	public void setDoc_age(int doc_age) {
		this.doc_age = doc_age;
	}

}

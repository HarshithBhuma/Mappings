package com.ex;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OneToMany {

	public static void main(String[] args) {

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();

		Student s1 = new Student();
		s1.setStu_id(1);
		s1.setStu_name("David");
		s1.setStu_age(21);

		Student s2 = new Student();
		s2.setStu_id(2);
		s2.setStu_name("Bob");
		s2.setStu_age(22);

		Set set = new HashSet();
		set.add(s1);
		set.add(s2);

		Department dept = new Department();
		dept.setDept_id(101);
		dept.setCollege("UNT");
		dept.setLocation("DP");
		dept.setStudent(set);

		s.save(dept);
		tx.commit();

	}

}

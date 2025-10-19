package com.ex;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OneToOne {

	public static void main(String[] args) {

		SessionFactory sf = HibernateUtil.getSessionFactory();
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();

		Doctor doc1 = new Doctor();
		doc1.setDoc_id(1);
		doc1.setDoc_name("Johnson");
		doc1.setDoc_age(34);

		Appointment app = new Appointment();
		app.setApp_id(1);
		app.setApp_location("Dallas");
		app.setDoc(doc1);

		s.save(app);
		tx.commit();

	}

}

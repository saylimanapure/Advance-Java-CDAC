package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.demo.model.Myproduct;

public class MyproductTest {

	public static void main(String[] args) {

		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session s = sf.openSession();
		Myproduct p = new Myproduct("sa",4,20);
		Myproduct p1 = new Myproduct("tt",5,30);
		Myproduct p2 = new Myproduct("aa",3,40);
		Myproduct p3 = new Myproduct("yu",6,90);

		Transaction tr=s.beginTransaction();
		s.persist(p);   
		s.persist(p1); 
		s.persist(p2); 
		s.persist(p3); 
		tr.commit();
		s.close();
		sf.close();
	}

}

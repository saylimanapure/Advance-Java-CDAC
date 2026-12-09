package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.demo.model.Myuser;

public class MyuserTest {

	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Myuser u1=new Myuser("ss","8766","s@gmail.com");   
		Myuser u2=new Myuser("er","9988","r@gmail.com");   //transient
		Myuser u3=new Myuser( "dfs","3333","hh@gmail.com");   //transient
		Transaction tr=session.beginTransaction();
		session.persist(u1);   
		session.persist(u2); 
		session.persist(u3); 
		tr.commit();
		session.close();
		sf.close();

	}

}

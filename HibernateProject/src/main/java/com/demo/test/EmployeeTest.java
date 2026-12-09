package com.demo.test;

import java.time.LocalDate;
import com.demo.model.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeTest {
	
	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		Employee e = new Employee("ramesh",78,LocalDate.of(2025, 9, 10));
		Employee e1 = new Employee("rame",983,LocalDate.of(2025, 6, 11));
		Employee e2 = new Employee("esh",132,LocalDate.of(2025, 10, 12));
		
		s.persist(e);
		s.persist(e1);
		s.persist(e2);
		tr.commit();
		

        Session s2=sf.openSession();
        Transaction tr1=s2.beginTransaction();
        Employee e3=s2.find(Employee.class, 14);
        if(e3!=null) {
        	System.out.println(e3);
        }else {
        	System.out.println("not found");
        }
        tr1.commit();
        s2.close();
        
		
		sf.close();
	}
}

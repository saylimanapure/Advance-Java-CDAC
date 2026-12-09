package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.model.Person;
import com.demo.model.Product;



public class TestFile {
	
	public static void main (String[]args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springconfig.xml");
		System.out.println("After ApplicationContext");
		
		Product p = (Product) ctx.getBean("p1");
		System.out.println(p);
		
		Product p2 = (Product) ctx.getBean("p2");
		System.out.println(p2);
		
		Person p1=(Person) ctx.getBean("per1");
	    System.out.println(p1);
		
       ((ClassPathXmlApplicationContext) ctx).close();
	}

}

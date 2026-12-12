package com.demo.test;
import com.demo.model.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestFile {

	public static void main(String[] args) {
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		
		Person p =(Person)ctx.getBean("person");
		System.out.println(p);
		
		Myuser u = (Myuser)ctx.getBean("myuser");
		System.out.println(u);
		
		
		
		((ClassPathXmlApplicationContext)ctx).close();
	}

}

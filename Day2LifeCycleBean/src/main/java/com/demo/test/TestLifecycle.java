package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestLifecycle {

	public static void main(String[] args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springConfig.xml");
       ((ClassPathXmlApplicationContext) ctx).close();
	}

}

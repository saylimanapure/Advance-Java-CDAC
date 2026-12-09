

package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.model.HelloWorld;
import com.demo.model.MyUser;


public class TestFile {

	public static void main(String[] args) {
		
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springconfig.xml");
		System.out.println("After ApplicationContext");
		HelloWorld hw=(HelloWorld)ctx.getBean("hwbean");
		System.out.println(hw.sayHello());
		
		MyUser user1=(MyUser) ctx.getBean("u1");
		//MyUser user1=(MyUser) ctx.getBean(MyUser.class);
		System.out.println(user1);
		
		MyUser user2=(MyUser) ctx.getBean("u2");
		//MyUser user1=(MyUser) ctx.getBean(MyUser.class);
		System.out.println(user2);
		
		MyUser user3=(MyUser) ctx.getBean("u3");
		//MyUser user1=(MyUser) ctx.getBean(MyUser.class);
		System.out.println(user3);
		
		
       ((ClassPathXmlApplicationContext) ctx).close();
	}

}

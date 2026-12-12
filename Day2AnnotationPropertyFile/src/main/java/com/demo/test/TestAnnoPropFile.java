package com.demo.test;
import com.demo.model.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestAnnoPropFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new AnnotationConfigApplicationContext(MySpringConfig.class);

		Product p = ctx.getBean("getProduct",Product.class);
		System.out.println(p);
		
		((AnnotationConfigApplicationContext)ctx).close();
	}

}

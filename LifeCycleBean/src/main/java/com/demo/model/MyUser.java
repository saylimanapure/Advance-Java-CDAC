package com.demo.model;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;


@Component
public class MyUser implements BeanNameAware,BeanFactoryAware,ApplicationContextAware,InitializingBean,DisposableBean{
	@Value("${user1.uid}")
        private int uid;
	@Value("${user1.uname}")
        private String uname;
	@Value("${user1.mob}")
        private String mob;
        
		public MyUser() {
			super();
			System.out.println("In MyUser default constructor");
		}
		public MyUser(int uid, String uname, String mob) {
			super();
			System.out.println("In MyUser parametrised  constructor");
			this.uid = uid;
			this.uname = uname;
			this.mob = mob;
		}
		public int getUid() {
			return uid;
		}
		public void setUid(int uid) {
			System.out.println("In MyUser setUid");
			this.uid = uid;
		}
		public String getUname() {
			return uname;
		}
		public void setUname(String uname) {
			System.out.println("In MyUser setUname");
			this.uname = uname;
		}
		public String getMob() {
			return mob;
		}
		public void setMob(String mob) {
			System.out.println("In MyUser setMob");
			this.mob = mob;
			
		}
		@Override
		public String toString() {
			return "MyUser [uid=" + uid + ", uname=" + uname + ", mob=" + mob + "]";
		}
		@Override
		public void setBeanName(String name) {
			System.out.println("In bean nameaware setBeanName method "+name);
			
		}
		@Override
		public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
			System.out.println("In BeanFactoryAware setBeanFactory method "+beanFactory.getClass().getName());
			
		}
		@Override
		public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
			System.out.println("In ApplicationContextaware setApplicationContext method "
		                 +applicationContext.getBeanDefinitionCount()+","+applicationContext.getApplicationName());
			
		}
		@Override
		public void afterPropertiesSet() throws Exception {
			System.out.println("In InitializingBean  afterPropertySet method ");
			
		}
		
//		//custom initialization
//		@PostConstruct
//		public void myinit() {
//			System.out.println("In custom initialization myinit method ");
//		}
		
		@Override
		public void destroy() throws Exception {
			System.out.println("In DisposableBean destroy method ");	
		}
		
		//custom destroy
//		@PreDestroy
//		public void mydestroy() {
//			System.out.println("In custom mydestroy method ");
//		}
        
        
}

package com.demo.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	@Value("11")
	private int id;
	@Value("Piu")
	private String pname;
	@Autowired
	private Address addr;
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Person(int id, String pname, Address addr) {
		super();
		this.id = id;
		this.pname = pname;
		this.addr = addr;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public Address getAddr() {
		return addr;
	}
	public void setAddr(Address addr) {
		this.addr = addr;
	}
	@Override
	public String toString() {
		return "Person [id=" + id + ", pname=" + pname + ", addr=" + addr + "]";
	}
	
	
	
}

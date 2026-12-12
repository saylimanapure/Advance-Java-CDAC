package com.demo.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component()
public class Myuser {
	@Value("${user1.uid}")
	private int uid;
	@Value("${user1.uname}")
	private String uname;
	@Value("${user1.mob}")
	private int mob;
	public Myuser() {
		super();
		
		System.out.println("default ctor");
	}
	public Myuser(int uid, String uname, int mob) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.mob = mob;
		System.out.println("para ctor");
	}
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public int getMob() {
		return mob;
	}
	public void setMob(int mob) {
		this.mob = mob;
	}
	@Override
	public String toString() {
		return "Myuser [uid=" + uid + ", uname=" + uname + ", mob=" + mob + "]";
	}
	
	
	
}

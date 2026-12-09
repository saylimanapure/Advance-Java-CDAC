package com.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Myproduct {
	@Id
	@GeneratedValue
	private int id;
	private String name;
	private int qty;
	private double price;

	public Myproduct() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Myproduct(String name, int qty, double price) {
		super();
		this.name = name;
		this.qty = qty;
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Myproduct [id=" + id + ", name=" + name + ", qty=" + qty + ", price=" + price + "]";
	}

}

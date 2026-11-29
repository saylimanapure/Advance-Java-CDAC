package com.demo.service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.demo.dao.ProductDao;
import com.demo.dao.ProductDaoImpl;
import com.demo.model.Product;

public class ProductServiceImpl implements ProductService {
	
	private ProductDao pdao;
	private String pname;
	public ProductServiceImpl() {
		this.pdao = new ProductDaoImpl();
	}
	
	
	@Override
	public boolean addnewProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter pid");
		int pid = sc.nextInt();
		System.out.println("enter name");
		String pname = sc.next();
		System.out.println("enter qty");
		int qty = sc.nextInt();
		System.out.println("enter price");
		double price = sc.nextDouble();
		
		System.out.println("enter date (dd/MM/yyyy)");
		String dt = sc.next();
		LocalDate ldt = LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		
		System.out.println("enter cid");
		int cid = sc.nextInt();
		System.out.println("enter imgfile");
		String pimagefile = sc.next();
		
		Product p=new Product(pid,pname,qty,price,ldt,cid,pimagefile);
		return pdao.saveProduct(p);
		
	}


	@Override
	public List<Product> displayall() {
		// TODO Auto-generated method stub
		return pdao.findAll();
	}


	@Override
	public boolean deleteProductById(int id) {
		
		return pdao.deleteById(id);
	}


	@Override
	public boolean updateProduct(Product p) {
		return pdao.updatebyid(p) ;
	}


	@Override
	public Product displaybyid(int id) {
		// TODO Auto-generated method stub
		return pdao.displaybyid(id);
	}


	@Override
	public List<Product> displaybyprice(double price) {
	    return pdao.displaybyprice(price);
	}


	@Override
	public List<Product> displaybycid(int cid) {
		// TODO Auto-generated method stub
		return pdao.displaybycid(cid);
	}


	@Override
	public List<Product> displaySortedByPrice() {
		// TODO Auto-generated method stub
		return pdao.displaysortedproduct();
	}

}

package com.demo.test;
import com.demo.model.*;
import com.demo.service.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ProductTest {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ProductService ps = new ProductServiceImpl();
		int choice = -1;
		
		do {
			System.out.println("""
					1.Add new product
					2.Delete product
					3.Update product
					4.display by id
					5.display all
					6.display by price
					7.display by cid
					8.display in sorted order of price
					0.exit
					""");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1 -> {
				
				boolean ans =ps.addnewProduct();
				if(ans) {
					System.out.println("added");
				}
				else {
					System.out.println("not added");
				}
				
			}
			
			case 2 -> {
				System.out.println("Entter id for Delete");
				int id = sc.nextInt();
				boolean status = ps.deleteProductById(id);
				if(status) {
					System.out.println("Deleted Successully");
				}else {
					System.out.println("Something Wrong");
				}
			}
			
			case 3 -> {
				System.out.println("enter id to be updated");
				int id = sc.nextInt();	
				
				 System.out.println("Enter new name");
				 String pname = sc.next();
				 System.out.println("Enter new qty");
				 int qty = sc.nextInt();
				 System.out.println("Enter new price");
				 double price = sc.nextDouble();
				 
				 System.out.println("Enter new date (dd/MM/yyyy)");
				 String dt = sc.next();
				 LocalDate ldt = LocalDate.parse(dt, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
				 
				 System.out.println("enter new cid");
				 int cid = sc.nextInt();
				 System.out.println("Enter new imgfile");
				 String pimagefile = sc.next();

				 Product p = new Product(id, pname, qty, price, ldt, cid, pimagefile);

				 boolean status = ps.updateProduct(p);

				    if(status) {
				        System.out.println("Updated Successfully");
				    } else {
				        System.out.println("Something Wrong");
				    }
				
			}
			
			case 4 -> {
				System.out.println("Enter product id");
				int id = sc.nextInt();
				
				Product p = ps.displaybyid(id);
				
				if(p!=null) {
					System.out.println(p);
				}
				else {
					System.out.println("Product not found");
				}
			}
			
			
			
			case 5 -> {
				List<Product>plist = ps.displayall();
				plist.forEach(System.out::println);
			}
			
			case 6 -> {
				System.out.println("Enter product price");
				double price = sc.nextDouble();
				
				List<Product> plist = ps.displaybyprice(price);
				
				if(plist.isEmpty()) {
					System.out.println("not found");
				}
				else {
					plist.forEach(System.out::println);
				}
			}
			
			case 7 -> {
				System.out.println("Enter product id");
				int cid = sc.nextInt();
				
				 List<Product> plist = ps.displaybycid(cid);
				 
				 if (plist.isEmpty()) {
				        System.out.println("Products not found");
				    } else {
				        plist.forEach(System.out::println);
				    }
			}
			
			case 8 -> {
				List<Product> plist = ps.displaySortedByPrice();

			    if (plist.isEmpty()) {
			        System.out.println("No products found");
			    } else {
			        plist.forEach(System.out::println);
			    }
			}
			
			case 0 -> {
				sc.close();
			}
			default -> {} 

			}
		}while(choice!=0);
		
	}

}

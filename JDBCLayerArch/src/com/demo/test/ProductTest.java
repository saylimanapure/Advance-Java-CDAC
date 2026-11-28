package com.demo.test;
import com.demo.model.*;
import com.demo.service.*;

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
			
			case 3 -> {}
			
			case 4 -> {}
			
			case 5 -> {
				List<Product>plist = ps.displayall();
				plist.forEach(System.out::println);
			}
			
			case 6 -> {}
			
			case 7 -> {}
			
			case 8 -> {}
			
			case 0 -> {
				sc.close();
			}
			default -> {} 

			}
		}while(choice!=0);
		
	}

}

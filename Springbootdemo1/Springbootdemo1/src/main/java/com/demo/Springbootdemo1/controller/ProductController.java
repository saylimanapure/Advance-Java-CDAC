package com.demo.Springbootdemo1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.Springbootdemo1.model.Product;
import com.demo.Springbootdemo1.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService ps;
	
	@GetMapping("/getproducts")
	public ModelAndView getAllProduct() {
		List<Product> plist = ps.getAllProducts();
		return new ModelAndView("displayproduct" ,"plist",plist);	
	}
	
	
	@GetMapping("/addproduct")
	public String showaddproduct(Model m) {
		m.addAttribute("product",new Product());
		return "insertProduct";
		
	}
	
	@PostMapping("/insertproduct")
	public ModelAndView insertProduct(@ModelAttribute Product p) {
		ps.addnewProduct(p);
		return new ModelAndView("redirect:/product/getproducts") ;
		
	}
	
	
	@GetMapping("/editProduct/{pid}")
	public ModelAndView editProduct(@PathVariable int pid) {
		Product p = ps.getbyid(pid);
		if(p!=null) {
			return new ModelAndView("editproduct","prod",p);
		}
		else {
		return new ModelAndView("redirect:/product/getproducts") ;
		}
	}
	
	
	@PostMapping("/updateProduct")
	public ModelAndView updateProduct(@ModelAttribute Product p) {
		ps.updateproduct(p);
		return new ModelAndView("redirect:/product/getproducts") ;
		
	}
	
	
	@GetMapping("/deleteProduct/{pid}")
	public ModelAndView deleteProduct(@PathVariable int pid) {
		ps.deleteProduct(pid);
		return new ModelAndView("redirect:/product/getproducts") ;
		
	}
		

}

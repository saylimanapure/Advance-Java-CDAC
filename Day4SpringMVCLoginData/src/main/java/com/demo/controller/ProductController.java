package com.demo.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import com.demo.model.*;
import com.demo.service.ProductService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Path;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService ps;
	
	static String upload_folder = "C:\\Users\\sayli\\Desktop\\Spring 8081\\Spring 8081\\Day4SpringMVCLoginData\\src\\main\\webapp\\images";
	
	@GetMapping("/viewproduct")
	public ModelAndView getallproducts(HttpSession session) {
		
		MyUser user1 = (MyUser) session.getAttribute("uname");	
		if((user1!=null) && (user1.getRole().equals("hr"))) {
			List<Product> plist = ps.getAllProduct();
			return new ModelAndView("displayproduct","plist",plist);
		}
		else{
		return new ModelAndView("loginform","message","Wrong credentials pls reenter");
	}
		
	}
		
	@GetMapping("/addproduct") 
	public String addnewProduct(Model model) {
		model.addAttribute("product",new Product());
		return "addproduct";
	}
	
	@PostMapping("/save")
	public String insertProduct(
	        @Valid @ModelAttribute("product") Product p,
	        BindingResult result,
	        @RequestParam("image") MultipartFile file)
	        throws IllegalStateException, IOException {

	    System.out.println("Product details: " + p);
	    System.out.println("Image name: " + file.getOriginalFilename());

	    if (result.hasErrors()) {
	        return "addproduct";
	    }

	    String fileName = file.getOriginalFilename();

	    String path = upload_folder + File.separator
	            + p.getPid() + fileName;

	    file.transferTo(new File(path));

	    p.setImagefilename(p.getPid() + fileName);

	    boolean status = ps.insertNewProduct(p);

	    return "redirect:/product/viewproduct";
	}

	@GetMapping("/image/{filename}")
	public void displayimage(@PathVariable("filename") String filename,HttpServletResponse response ) throws IOException {
		System.out.println("in display image");
		System.out.println(filename);
		File file = new File(upload_folder,filename);
		
		if(!file.exists()) {
			return;
		}
		response.setContentType(Files.probeContentType(file.toPath()));
		Files.copy(file.toPath(), response.getOutputStream());
		
	}

	

	
	
}

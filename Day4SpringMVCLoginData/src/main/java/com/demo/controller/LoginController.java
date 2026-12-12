	package com.demo.controller;
import com.demo.model.*;
import com.demo.service.Loginservice;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
//@RequestMapping("/login/")
public class LoginController {
	
	@Autowired
	private Loginservice ls;
	
	@GetMapping("/")
	public String displayform() {
		return "loginform";
	}
	
	@PostMapping("/validate")
	public ModelAndView validateUser(@RequestParam("uname")String uname,
			@RequestParam("pwd")String pwd,HttpSession session) {
		System.out.println("uname : "+ uname +"pass : "+pwd);
		
		MyUser user1 = ls.validateUser(uname,pwd);
		
		System.out.println(user1);
		if(user1 != null) {
			session.setAttribute("uname", user1);
			return new ModelAndView ("redirect:/product/viewproduct");
		}
		else {
			return new ModelAndView ("failure" ,"msg","INValid user");
		}
		
		
	}

}

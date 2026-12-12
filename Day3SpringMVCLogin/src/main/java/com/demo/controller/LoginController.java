package com.demo.controller;
import com.demo.model.*;
import com.demo.service.Loginservice;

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
			@RequestParam("pwd")String pwd) {
		System.out.println("uname : "+ uname +"pass : "+pwd);
		
		MyUser user1 = ls.validateUser(uname,pwd);
		if(user1 != null) {
			return new ModelAndView ("success" ,"msg","Valid user");
		}
		else {
			return new ModelAndView ("failure" ,"msg","INValid user");
		}
		
		
	}

}

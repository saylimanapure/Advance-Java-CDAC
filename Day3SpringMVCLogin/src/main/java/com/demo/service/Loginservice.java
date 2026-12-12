package com.demo.service;

import org.springframework.stereotype.Service;

import com.demo.model.MyUser;

@Service
public interface Loginservice {

	MyUser validateUser(String uname, String pwd);

}

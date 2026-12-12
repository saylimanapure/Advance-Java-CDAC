package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.Logindao;
import com.demo.model.MyUser;


@Service
public class LoginserviceImpl implements Loginservice {
	
	@Autowired
	private Logindao ldao;
	
	
	@Override
	public MyUser validateUser(String uname, String pwd) {
		// TODO Auto-generated method stub
		return ldao.authenticateUser(uname,pwd);
	}

}

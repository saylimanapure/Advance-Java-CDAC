package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CurrencyConverter extends HttpServlet{
	
	
	
	public void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		double rupees=Double.parseDouble(req.getParameter("rs"));
		//String convert=req.getParameter("curr");
		double amt=0;
			 amt=rupees/100;
		
		
	
		       out.println("<p>Converted Amount : "+amt +"</p>");
	}

}

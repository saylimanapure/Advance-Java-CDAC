package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MyCalculateServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req ,HttpServletResponse res) throws IOException {
		PrintWriter out = res.getWriter();
		res.setContentType("text/html");
		out.print("<h1>Welcome to servlet</h1>");
		int n1 = Integer.parseInt(req.getParameter("n1"));
		int n2 = Integer.parseInt(req.getParameter("n2"));
		String btn = req.getParameter("btn");
		switch (btn) {
		case "add" :
			int ans = n1 + n2;
			out.println("<h3>Addition is: "+ans+"</h3>");
		break;
		case "sub" :
			int ans1 = n1 - n2;
			out.println("<h3>Subtraction is: "+ans1+"</h3>");
		break;
		}

		
	}

}

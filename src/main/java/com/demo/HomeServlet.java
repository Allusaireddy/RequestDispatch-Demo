package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession();
		
		String username = req.getParameter("uname");
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		out.println("<h1>Welcome to :"+session.getAttribute("username")+"</h1>");
		out.println("<h3>Choose your Selected Course</h3>");
		out.println("<a href='java'>java</a> <br><br>");
		out.println("<a href='python'>Python</a> <br><br>");
		out.println("<a href='logout'>Logout</a> <br><br>");
	}

}

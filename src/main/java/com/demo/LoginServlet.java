package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
		protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
			
			String username = req.getParameter("uname");
			String password = req.getParameter("pwd");
			res.setContentType("text/html");
			PrintWriter out = res.getWriter();
			
			if(username.equals("keerthi") && password.equals("keerthi123"))
			{
				HttpSession session = req.getSession();
				session.setAttribute("username", username);
				session.setAttribute("password", password);
				
				RequestDispatcher rd = req.getRequestDispatcher("home");	
				rd.forward(req, res);
			}
			else {
				out.println("<h2 style='color:red'>Please Enter Valid Username and Password</h2>");
				RequestDispatcher rd = req.getRequestDispatcher("/index.html");
				rd.include(req, res);
			}
	}

}





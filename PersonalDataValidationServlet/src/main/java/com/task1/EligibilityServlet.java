package com.task1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/es")
public class EligibilityServlet extends HttpServlet 
{

	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest req,HttpServletResponse res)
					throws ServletException,IOException
	{
		String name = req.getParameter("name");
		String adhar = req.getParameter("adhar");
		int age = Integer.parseInt(req.getParameter("age"));
		String Country = req.getParameter("country");
		String gender = req.getParameter("gender");
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(gender.equalsIgnoreCase("male"))
		{
			if(age>21 && age<60) {
				req.getRequestDispatcher("Data.jsp").forward(req, res);
			}
			else {
				pw.print("<center><h3>Age is Invalid</h3></center>");
				req.getRequestDispatcher("PersonalData.html").include(req, res);
			}
		}
		else {
			if(age>18 && age<60)
			{
				
				req.getRequestDispatcher("Data.jsp").forward(req, res);
			}
			else
			{
				pw.print("<center><h3>Age is Invalid</h3></center>");
				req.getRequestDispatcher("PersonalData.html").include(req, res);
			}
		}
	}

}

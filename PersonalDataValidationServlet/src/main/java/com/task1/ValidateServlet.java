package com.task1;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/pds")
public class ValidateServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest req,HttpServletResponse res) 
					throws IOException,ServletException
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		String name = req.getParameter("name");
		String adhar = req.getParameter("adhar");
		
		if((name.isBlank() || name==null)) {
			pw.println("<center><h3>Name is invalid</h3></center>");
			RequestDispatcher rd = req.getRequestDispatcher("PersonalData.html");
			rd.include(req, res);
		}
		else if(adhar.length()!=12) {
			pw.println("<center><h3>Adhar num is invalid</h3></center>");
			RequestDispatcher rd = req.getRequestDispatcher("PersonalData.html");
			rd.include(req, res);
		}
		
		else {
			RequestDispatcher rd = req.getRequestDispatcher("/es");
			rd.forward(req, res);
		}
		
	}

}

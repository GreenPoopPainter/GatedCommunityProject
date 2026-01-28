package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.ComplaintsDao;
import com.model.Complaints;


@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
HttpSession session = request.getSession();
		
		String user_id = (String)session.getAttribute("username");
		long complaint_id = (long) Integer.parseInt(request.getParameter("complaint_id"));
		Complaints complaint = new Complaints(complaint_id,user_id);
		ComplaintsDao c = new ComplaintsDao();
		Complaints status = c.viewComplaintStatus(complaint);
		
		
		session.setAttribute("complaint_id", complaint_id);
		
		
			request.setAttribute("status", status);
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("UpdateInterface.jsp");
			requestDispatcher.forward(request, response);
	}

}

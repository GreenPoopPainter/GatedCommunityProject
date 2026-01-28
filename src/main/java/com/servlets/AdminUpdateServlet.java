package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.ComplaintsDao;
import com.model.Complaints;


@WebServlet("/AdminUpdateServlet")
public class AdminUpdateServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		long complaaint_id = Integer.parseInt(request.getParameter("complaint_id"));
		String resolution = request.getParameter("resolution");
		String status = request.getParameter("status");
		
		Complaints complaint = new Complaints();
		complaint.setComplaint_id(complaaint_id);
		complaint.setResolution(resolution);
		complaint.setStatus(status);
		
		ComplaintsDao c = new ComplaintsDao();
		c.adminUpdateStatus(complaint);
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("Admin.jsp");
		dispatcher.forward(request, response);
	}

}

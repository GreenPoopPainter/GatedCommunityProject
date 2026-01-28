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


@WebServlet("/SubmitComplaintServlet")
public class SubmitComplaintServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		
		String user_id = (String)session.getAttribute("username");
		String complaint_text = request.getParameter("complaint_text");
		
		Complaints c = new Complaints(user_id, complaint_text);
		
		ComplaintsDao cmp = new ComplaintsDao();
		long complaint_id = cmp.submitComplaint(c);
		System.out.println(complaint_id);
		
		session.setAttribute("user_id", user_id);
		session.setAttribute("complaint_id", complaint_id);
		
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("DisplaySubmittedComplaintId.jsp");
		requestDispatcher.forward(request, response);
	}

}

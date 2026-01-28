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


@WebServlet("/SubmitUpdateComplaintServlet")
public class SubmitUpdateComplaintServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		
		String user_id = (String)session.getAttribute("username");
		
		String complaint_text = request.getParameter("complaint_text");
		
		long complaint_id = (long)session.getAttribute("complaint_id");
	
		Complaints c = new Complaints(complaint_id, user_id, complaint_text);
		ComplaintsDao com = new ComplaintsDao();
		com.updateComplaint(c);
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("UserPage.jsp");
		requestDispatcher.forward(request, response);
	}

}

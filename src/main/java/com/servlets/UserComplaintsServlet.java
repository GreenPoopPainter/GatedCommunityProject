package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.dao.ComplaintsDao;
import com.model.AppUsers;
import com.model.Complaints;


@WebServlet("/UserComplaintsServlet")
public class UserComplaintsServlet extends HttpServlet {
	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	HttpSession session = request.getSession();
	String username = (String)session.getAttribute("username");
	AppUsers users = new AppUsers();
	users.setUsername(username);
		ComplaintsDao cmp = new ComplaintsDao();
		Complaints c = new Complaints();
		List<Complaints> cmpList = cmp.getAllComplaintsForUser(users);
		
		request.setAttribute("cmpList", cmpList);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("ViewComplaints.jsp");
		requestDispatcher.forward(request, response);
	}

}

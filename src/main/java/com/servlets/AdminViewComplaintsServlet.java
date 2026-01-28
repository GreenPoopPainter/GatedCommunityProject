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


@WebServlet("/AdminViewComplaintsServlet")
public class AdminViewComplaintsServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		String username = (String)session.getAttribute("username");
		session.setAttribute("username", username);
		
		
			ComplaintsDao cmp = new ComplaintsDao();
			
			List<Complaints> cmpList = cmp.getAllComplaintsForAdmin();
			
			request.setAttribute("cmpList", cmpList);
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("ViewComplaintsAdmin.jsp");
			requestDispatcher.forward(request, response);
		}
	}



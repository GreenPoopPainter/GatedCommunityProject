package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.http.HttpRequest;

import com.dao.UserDao;
import com.model.AppUsers;
import com.model.Role;


@WebServlet("/login")
public class Login extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		AppUsers users = new AppUsers(username, password);
		UserDao userDao = new UserDao();
		boolean isPresent = userDao.validateUser(users);
		
		
		
		if(isPresent) {
			HttpSession session = request.getSession();
			String name = users.getUsername();
			session.setAttribute("username", name);
			
			Role role = userDao.validateRole(users);
			if(role==Role.ADMIN) {
				
				RequestDispatcher requestDispatcher = request.getRequestDispatcher("Admin.jsp");
				requestDispatcher.forward(request, response);
			}else {
				
				RequestDispatcher requestDispatcher = request.getRequestDispatcher("UserPage.jsp");
				requestDispatcher.forward(request, response);
			}	
		}else {
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("Index.html");
			requestDispatcher.forward(request, response);
		}
		
		
	}

}

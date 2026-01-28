package com.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.UserDao;
import com.model.AppUsers;
import com.model.Role;

/**
 * Servlet implementation class SignUp
 */
@WebServlet("/SignUp")
public class SignUp extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String confirmPassword = request.getParameter("confirm-password");
		Role roleParam = Role.valueOf(request.getParameter("role"));
		if(password.equals(confirmPassword)) {
			AppUsers users = new AppUsers(username, password, roleParam);
			UserDao userDao = new UserDao();
			userDao.saveUser(users);
			RequestDispatcher dispatcher = request.getRequestDispatcher("Index.html");
			dispatcher.forward(request, response);
		}else {
			System.out.println(" Please check the entered password and confirm password. Both should match");
		}
	}

}

package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.Jdbc_conn.Jdbc_conn;
import com.dao.userdaoimp;
import com.model.user;

/**
 * Servlet implementation class registerservlet
 */
@WebServlet("/registerservlet")
public class registerservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public registerservlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		userdaoimp udao = new userdaoimp();
		String action = request.getParameter("action");
		
		if(action.equals("edit")) {
			String id = request.getParameter("id");
			user u = udao.fetchalldata(Integer.parseInt(id));
			request.setAttribute("edit", u);
			RequestDispatcher rd = request.getRequestDispatcher("edit.jsp");
			rd.forward(request, response);
		}
		else if(action.equals("update")) {
			String id = request.getParameter("id");
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			String password=request.getParameter("password");
			String mobile=request.getParameter("mobile");
			
			user u = new user();
			u.setId(Integer.parseInt(id));
			u.setname(name);
			u.setPassword(password);
			u.setemail(email);
			u.setMobile(mobile);
			
			String s = udao.update(u);
			if(s.equals("success")) {
				request.setAttribute("msg", "data updated successfully");
				RequestDispatcher rd = request.getRequestDispatcher("Showdata");
				rd.forward(request, response);
			}
		}
		else if(action.equals("delete")) {
			String id = request.getParameter("id");
			String s = udao.delete(Integer.parseInt(id));
			if(s.equals("success")) {
				request.setAttribute("msg", "data deleted successfully");
				RequestDispatcher rd = request.getRequestDispatcher("Showdata");
				rd.forward(request, response);
			}
		}
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String mobile=request.getParameter("mobile");
		
		user u = new user();
		u.setname(username);
		u.setPassword(password);
		u.setemail(email);
		u.setMobile(mobile);
		
		
		userdaoimp udao = new userdaoimp();
		String s = udao.insert(u);
		if(s.equals("success")) {
			request.setAttribute("msg", "data inserted successfully");
			RequestDispatcher rd = request.getRequestDispatcher("front.jsp");
			rd.forward(request, response);
		
		doGet(request, response);
	}
	
}
}
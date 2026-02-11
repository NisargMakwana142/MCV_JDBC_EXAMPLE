	package com.dao;

import com.model.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Jdbc_conn.Jdbc_conn;

public class userdaoimp implements userdao{
	
	Jdbc_conn jdb=new Jdbc_conn();
	Connection con;

	@Override
	public String insert(user u) {
		// TODO Auto-generated method stub
		con=jdb.gConnection();
		
		try {
			PreparedStatement psmt = con.prepareStatement("insert into user(name,password,email,mobile) values(?,?,?,?)");
			psmt.setString(1, u.getname());
			psmt.setString(2, u.getPassword());
			psmt.setString(3, u.getemail());
			psmt.setString(4, u.getMobile());
			
			int i=psmt.executeUpdate();
			if(i>0) {
				return "success";
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return null;
	}

	@Override
	public user login(String email, String password) {
		// TODO Auto-generated method stub
		
		con=jdb.gConnection();
		try {
			PreparedStatement psmt = con.prepareStatement("select * from user where email=? and password=?");
			psmt.setString(1, email);
			psmt.setString(2, password);
			
			ResultSet rs = psmt.executeQuery();
			user u = null;
			while(rs.next()) {
				u=new user();
				u.setId(rs.getInt("id"));
				u.setname(rs.getString("name"));
				u.setemail(rs.getString("email"));
				u.setMobile(rs.getString("mobile"));
				u.setPassword(rs.getString("password"));
			}
			
			return u;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public List<user> getalldata() {
		// TODO Auto-generated method stub
		con=jdb.gConnection();
		try {
			PreparedStatement psmt = con.prepareStatement("select * from user");
			ResultSet rs = psmt.executeQuery();
			ArrayList<user> al = new ArrayList<user>();
			user u;
			while(rs.next()) {
				u=new user();
				u.setId(rs.getInt("id"));
				u.setname(rs.getString("name"));
				u.setemail(rs.getString("email"));
				u.setMobile(rs.getString("mobile"));
				u.setPassword(rs.getString("password"));
				al.add(u);
			}
			return al;
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public user fetchalldata(int id) {
		// TODO Auto-generated method stub
		con=jdb.gConnection();
		
		try {
			PreparedStatement psmt = con.prepareStatement("select * from user where id=?");
			psmt.setInt(1, id);
			
			ResultSet rs = psmt.executeQuery();
			user u = null;
			while(rs.next()) {
				u=new user();
				u.setId(rs.getInt("id"));
				u.setname(rs.getString("name"));
				u.setemail(rs.getString("email"));
				u.setMobile(rs.getString("mobile"));
				u.setPassword(rs.getString("password"));
			}
			
			return u;
		
		
	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public String update(user u) {
		// TODO Auto-generated method stub
		con=jdb.gConnection();
		try {
			PreparedStatement psmt = con.prepareStatement("update user set name=?,password=?,email=?,mobile=? where id=?");
			psmt.setString(1, u.getname());
			psmt.setString(2, u.getPassword());
			psmt.setString(3, u.getemail());
			psmt.setString(4, u.getMobile());
			psmt.setInt(5, u.getId());
			
			int i=psmt.executeUpdate();
			if(i>0) {
				return "success";
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		return null;
	}

	@Override
	public String delete(int id) {
		// TODO Auto-generated method stub
		con=jdb.gConnection();
		try {
			PreparedStatement psmt = con.prepareStatement("delete from user where id=?");
			psmt.setInt(1, id);
			
			int i=psmt.executeUpdate();
			if(i>0) {
				return "success";
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

}

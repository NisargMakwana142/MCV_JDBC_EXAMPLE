package com.dao;

import java.util.List;

import com.model.user;

public interface userdao {
	
	public String insert(user u);
	
	public user login(String email,String password);
	
	public List<user> getalldata();
	
	public user fetchalldata(int id);
	
	public String update(user u);
	
	public String delete(int id);
	
}

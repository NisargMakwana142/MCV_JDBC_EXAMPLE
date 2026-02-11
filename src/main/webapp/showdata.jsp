<%@page import="java.sql.ResultSet"%>
<%@page import="com.model.user"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
List<user> list = (List<user>) request.getAttribute("showdata");


%>
<table>
<tr>
<th>ID</th>
<th>Name</th>
<th>Password</th>
<th>Email</th>
<th>mobile</th>
</tr>
<%
for(user u : list) { 
%>	

<tr>
<td><%=u.getId()%></td>
<td><%=u.getname()%></td>
<td><%=u.getPassword()%></td>
<td><%=u.getemail()%></td>
<td><%=u.getMobile()%></td>
    	<td><a href="registerservlet?action=edit&id=<%=u.getId()%>">Edit</a></td>
		<td><a href="registerservlet?action=delete&id=<%=u.getId()%>">Delete</a></td>
</tr>
<% 
}
%>

</table>
</body>
</html>
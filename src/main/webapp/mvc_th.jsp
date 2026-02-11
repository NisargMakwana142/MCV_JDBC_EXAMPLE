<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

//MVC architecture

Model
-represents the data and business logic
-talks to the database
-applies business rules

//View
-represent user interface
-jsp, html, css, javascript
-shows what controller sends
-should not contain business logic

//Controller
-handles user requests and routes it to appropriate model and view [ dao (data access object) ]
-send data to view
-controls application flow



</body>
</html>
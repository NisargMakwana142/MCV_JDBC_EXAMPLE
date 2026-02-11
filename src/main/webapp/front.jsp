<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
    body {
        font-family: Arial, sans-serif;
        margin: 0;
        background: #fafafa;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .box {
        width: 380px;
        background: #fff;
        border: 1px solid #e0e0e0;
        border-radius: 10px;
        padding: 32px 40px;
        box-shadow: 0 4px 7px rgba(0, 0, 0, 0.05);
    }

    .logo {
        text-align: center;
        font-size: 26px;
        font-weight: 600;
        color: #5f6368;
        margin-bottom: 18px;
    }

    input[type="text"],
    input[type="password"] {
        width: 100%;
        padding: 13px;
        margin: 12px 0;
        border: 1px solid #dadce0;
        border-radius: 6px;
        font-size: 15px;
        transition: 0.2s;
    }

    input:focus {
        border-color: #1a73e8;
        box-shadow: 0 0 2px rgba(26,115,232,0.5);
        outline: none;
    }

    .btn {
        width: 100%;
        padding: 13px;
        margin-top: 10px;
        background: #1a73e8;
        color: white;
        border: none;
        border-radius: 6px;
        font-size: 16px;
        cursor: pointer;
        transition: 0.2s;
    }

    .btn:hover {
        background: #155fc1;
    }

    .bottom {
        margin-top: 18px;
        text-align: center;
        font-size: 14px;
    }

    .bottom a {
        color: #1a73e8;
        text-decoration: none;
        font-weight: 500;
    }

    .bottom a:hover {
        text-decoration: underline;
    }

    .msg {
        text-align: center;
        margin-top: 12px;
        font-size: 15px;
        font-weight: bold;
        color: red;
    }
</style>


<script>
function validateForm() {
    let username = document.loginform.username.value;
    let password = document.loginform.password.value;
    
   
    let msg = document.getElementById("msg");

    msg.innerHTML = "";

    if (username == "") {
        msg.innerHTML = "Username is required!";
        return false;
    }
    if (password == "") {
        msg.innerHTML = "Password is required!";
        return false;
    }
    

    return true;
}

</script>



</head>
<body>

<div class="box">
    <div class="logo">Login</div>

    <form name="loginform" action="Loginservlet" method="post" onsubmit="return validateForm()">
        <input type="text" name="email" placeholder="Enter email">
        <input type="password" name="password" placeholder="Enter password">

        <input class="btn" type="submit"/>
        <div class="msg" id="msg">${msg}</div>

        <div class="bottom">
            New here? <a href="register.jsp">Create account</a>
        </div>
    </form>
</div>

</body>
</html>
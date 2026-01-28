<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #0078D4, #00B4FF);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            background-color: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
            text-align: center;
            width: 400px;
        }

        h1 {
            margin-bottom: 20px;
            color: #333;
        }

        .welcome {
            font-size: 18px;
            color: #555;
            margin-bottom: 30px;
        }

        form {
            margin: 15px 0;
        }

        input[type="submit"] {
            background-color: #0078D4;
            color: white;
            border: none;
            padding: 12px 25px;
            font-size: 16px;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.3s ease;
            width: 100%;
        }

        input[type="submit"]:hover {
            background-color: #005fa3;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Admin Dashboard</h1>
        <div class="welcome">
            Welcome, <strong><%= session.getAttribute("username") %></strong>
        </div>

        <form action="AdminViewComplaintsServlet" method="post">
            <input type="submit" value="📋 View All Complaints">
        </form>

        <form action="AdminUpdateComplaintsForm.jsp" method="post">
            <input type="submit" value="🛠️ Update Complaint Status">
        </form>
    </div>

</body>
</html>
    
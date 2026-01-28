<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #00B4FF, #0078D4);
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
            width: 450px;
            text-align: center;
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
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
            width: 100%;
            background-color: #0078D4;
            color: white;
            border: none;
            padding: 12px;
            font-size: 16px;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        input[type="submit"]:hover {
            background-color: #005fa3;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>User Dashboard</h1>
        <div class="welcome">
            Welcome, <strong><%= session.getAttribute("username") %></strong>
        </div>

        <form action="UserComplaintsServlet" method="post">
            <input type="submit" value="📋 View Complaints">
        </form>

        <form action="SubmitComplaint.jsp" method="post">
            <input type="submit" value="📝 Submit Complaint">
        </form>

        <form action="ViewComplaintStatus.jsp" method="post">
            <input type="submit" value="🔍 View Complaint Status">
        </form>

        <form action="UpdateComplaint.jsp" method="post">
            <input type="submit" value="🛠️ Update Complaint">
        </form>
    </div>

</body>
</html>
    
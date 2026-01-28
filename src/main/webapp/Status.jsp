<%@ page language="java" import ="com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Complaint History</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #00B4FF, #0078D4);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            background-color: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
            width: 80%;
            max-width: 800px;
        }

        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ccc;
            text-align: center;
        }

        th {
            background-color: #0078D4;
            color: white;
        }

        td {
            background-color: #f9f9f9;
        }

        .no-data {
            text-align: center;
            font-style: italic;
            color: #777;
        }

        a {
            display: inline-block;
            background-color: #0078D4;
            color: white;
            text-decoration: none;
            padding: 12px 25px;
            border-radius: 6px;
            font-size: 16px;
            transition: background-color 0.3s ease;
            text-align: center;
        }

        a:hover {
            background-color: #005fa3;
        }

        hr {
            margin: 30px 0;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Hi <%= session.getAttribute("username") %>, here is your Complaint History</h1>
        <hr>

        <table>
            <tr>
                <th>Complaint ID</th>
                <th>User ID</th>
                <th>Complaint Text</th>
                <th>Status</th>
            </tr>

            <% Complaints cmp = (Complaints) request.getAttribute("status");
               if (cmp != null) { %>
                <tr>
                    <td><%= cmp.getComplaint_id() %></td>
                    <td><%= cmp.getUser_id() %></td>
                    <td><%= cmp.getComplaint_text() %></td>
                    <td><%= cmp.getStatus() %></td>
                </tr>
            <% } else { %>
                <tr>
                    <td colspan="4" class="no-data">No complaints found.</td>
                </tr>
            <% } %>
        </table>

        <hr>
        <div style="text-align: center;">
            <a href="UserPage.jsp">Continue to Home Page</a>
        </div>
    </div>

</body>
</html>
    
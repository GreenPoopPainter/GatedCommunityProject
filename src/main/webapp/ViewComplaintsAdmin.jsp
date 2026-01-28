<%@ page language="java" import="java.util.*,com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Registered Complaints</title>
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
            width: 95%;
            max-width: 1100px;
        }

        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 30px;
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

        .continue {
            text-align: center;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Hi <%= session.getAttribute("username") %>, here are all the registered complaints</h1>
        <hr>

        <table>
            <tr>
                <th>Complaint ID</th>
                <th>User ID</th>
                <th>Complaint Text</th>
                <th>Complaint Date</th>
                <th>Status</th>
                <th>Resolution</th>
                <th>Resolved Date</th>
                <th>Last Updated</th>
            </tr>

            <% 
                List<Complaints> cmpList = (List<Complaints>) request.getAttribute("cmpList");
                if (cmpList != null && !cmpList.isEmpty()) {
                    for (Complaints c : cmpList) {
            %>
                <tr>
                    <td><%= c.getComplaint_id() %></td>
                    <td><%= c.getUser_id() %></td>
                    <td><%= c.getComplaint_text() %></td>
                    <td><%= c.getComplaint_date() %></td>
                    <td><%= c.getStatus() %></td>
                    <td><%= c.getResolution() %></td>
                    <td><%= c.getResolved_date() %></td>
                    <td><%= c.getLast_updated() %></td>
                </tr>
            <% 
                    }
                } else {
            %>
                <tr>
                    <td colspan="8" class="no-data">No complaints found.</td>
                </tr>
            <% } %>
        </table>

        <hr>
        <div class="continue">
            <a href="Admin.jsp">Continue to Home Page</a>
        </div>
    </div>

</body>
</html>
    
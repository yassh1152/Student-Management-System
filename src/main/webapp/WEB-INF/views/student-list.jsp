<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management System</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
          rel="stylesheet"
          integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
          crossorigin="anonymous">

    <style>
        /* Global Page Font (Monaco for body) */
        body {
            font-family: Monaco, monospace;
            background-color: #f9fafb;
        }

        /* Heading: Times New Roman, red, not bold */
        h1 {
            font-family: 'Times New Roman', Times, serif;
            font-weight: normal;
            font-size: 32px;
            color: red;
            text-align: center;
            margin-top: 30px;
            margin-bottom: 40px;
        }

        /* Table styling */
        table {
            width: 70%;
            margin: 0 auto;
            border-collapse: collapse;
            font-size: 16px;
        }

        th, td {
            padding: 12px 15px;
            text-align: center;
            border: 1px solid #ddd;
        }

        th {
            background-color: #e9ecef;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        /* Add button container */
        .add-button-container {
            text-align: center;
            margin-top: 50px;
            margin-bottom: 30px;
        }

        /* Buttons */
        .btn {
            padding: 8px 20px;
            font-size: 15px;
            border-radius: 6px;
        }
    </style>
</head>

<body>
    <h1>Student Management System</h1>

    <table class="table table-striped table-bordered">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Mobile</th>
                <th>Country</th>
                <th colspan="2">Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.mobile}</td>
                    <td>${student.country}</td>
                    <td>
                        <a href="/StudentManagementSystem/updateStudent?userID=${student.id}"
                           class="btn btn-outline-primary btn-sm">Update</a>
                    </td>
                    <td>
                        <a href="/StudentManagementSystem/deleteStudent?userID=${student.id}"
                           class="btn btn-outline-danger btn-sm"
                           onclick="return confirm('Are you sure you want to delete this student?');">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <!-- Add Button -->
    <div class="add-button-container">
        <form action="showAddStudent">
            <input type="submit" value="ADD" class="btn btn-outline-success">
        </form>
    </div>
</body>
</html>

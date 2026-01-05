<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management System</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
          rel="stylesheet"
          integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
          crossorigin="anonymous">

    <style>
        body {
            font-family: Monaco, monospace;
            background-color: #f8f9fa;
            margin: 0;
            padding: 0;
        }

        h1 {
            font-family: Arial, sans-serif;
            font-weight: normal;
            color: red;
            margin-top: 40px;
            margin-bottom: 30px;
            text-align: center;
        }

        form {
            background-color: white;
            padding: 30px 50px;
            border-radius: 12px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            display: inline-block;
            text-align: left;
        }

        label {
            display: inline-block;
            width: 100px;
            text-align: right;
            margin-right: 20px;
            font-size: 18px;
        }

        input[type="text"],
        input[type="number"],
        input[type="tel"] {
            width: 250px;
            padding: 6px 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-family: Monaco, monospace;
            font-size: 16px;
            margin-bottom: 15px;
        }

        input[type="submit"] {
            background-color: #198754;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 8px 20px;
            font-size: 16px;
            margin-left: 130px;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #157347;
        }
    </style>
</head>

<body>
    <div align="center">
        <h1>Student Management System</h1>

        <form:form action="save-student" modelAttribute="student" method="POST">
            <div>
                <label>Name:</label>
                <form:input path="name" />
            </div>

            <div>
                <label>Mobile:</label>
                <form:input path="mobile" />
            </div>

            <div>
                <label>Country:</label>
                <form:input path="country" />
            </div>

            <div>
                <input type="submit" value="Submit" />
            </div>
        </form:form>
    </div>
</body>
</html>

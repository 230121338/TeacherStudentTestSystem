<%-- 
    Document   : admin
    Created on : 18 May 2026, 9:26:09 PM
    Author     : ximfu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Page</title>
                        <style>
    body {
        font-family: Arial, Helvetica, sans-serif;
        background: #f4f6f9;
        margin: 0;
        padding: 0;
        color: #333;
    }

    h1, h2 {
        text-align: center;
        color: #2c3e50;
        margin-top: 20px;
    }

    .container {
        width: 80%;
        max-width: 700px;
        margin: 30px auto;
        background: #fff;
        padding: 25px;
        border-radius: 8px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
    }

    td {
        padding: 10px;
        vertical-align: top;
    }

    input[type="text"], input[type="number"], select {
        width: 95%;
        padding: 8px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }

    input[type="submit"] {
        background: #3498db;
        color: #fff;
        padding: 10px 18px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-weight: bold;
    }

    input[type="submit"]:hover {
        background: #2980b9;
    }

    a {
        color: #3498db;
        text-decoration: none;
        font-weight: bold;
    }

    a:hover {
        text-decoration: underline;
    }

    .result-pass {
        color: green;
        font-weight: bold;
    }

    .result-fail {
        color: red;
        font-weight: bold;
    }
</style>
    </head>
    <body>
        <div class="container" >
        <h1>Admin Page</h1>
        <p>
            Please select one of the following options below:
        </p>
        <ul>
            <li>Click <b><a href="seach_student.jsp" >here</a></b> to search student.</li>
            <li>Click <b><a href="passed_student.jsp" >here</a></b> to view student who passed.</li>
            <li>Click <b><a href="failed_student.jsp" >here</a></b> to view students that have failed.</li>
            <li>Click <b><a href="oldest_student.jsp" >here</a></b> to view the oldest students</li>
            <li>Click <b><a href="all_student.jsp" >here</a></b> to view all students.</li>
            
        </ul>
        <p>
            Please click <a href="index.html" >here</a> to go back:
        </p>
        </div>
    </body>
</html>

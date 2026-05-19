<%-- 
    Document   : seach_student
    Created on : 19 May 2026, 2:44:59 PM
    Author     : ximfu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search Student Page</title>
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
        <div class="container">
        <h1>Search Student</h1>
        <p>
            Please provide the student name :
        </p>
        <form action="SeachStudentServlet.do" method="POST" >
            <table>
                <tr>
                    <td>Name : </td>
                    <td><input type="text" name="name" /></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="SEARCH" /></td>
                </tr>
            </table>
        </form>
        <p>
            Please click <a href="admin.jsp" >here</a> to go back.
        </p>
        </div>
    </body>
</html>

<%-- 
    Document   : student_test
    Created on : 18 May 2026, 6:56:26 PM
    Author     : ximfu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student Test Page</title>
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
        <h1>Student Test Page</h1>
        <p>
            Please provide the name and answer the following questions:
        </p>
        <form action="StudentAnsServlet.do" method="POST" > 
            <table>
                <tr>
                    <td>Name : </td>
                    <td><input type="text" name="name" /></td>
                </tr>
                <tr>
                    <td>
                        Question 1 :<br>
                        The product of 1 + 1 = <br>
                        A.8<br>
                        B.9<br>
                        C.2<br>
                        D.non
                    </td>
                    <td>
                        <select name="sq1" >
                            <option>--Ans--</option>
                            <option value="a" >A</option>
                            <option value="b" >B</option>
                            <option value="c" >C</option>
                            <option value="d" >D</option>
                        </select>
                    </td>
                </tr>
                <tr>
                   <td>
                       Question 2 :<br>
                       The division of 16/2 <br>
                       A.9<br>
                       B.8<br>
                       C.10<br>
                       D.15
                   </td>
                    <td>
                        <select name="sq2" >
                            <option>--Ans--</option>
                            <option value="a" >A</option>
                            <option value="b" >B</option>
                            <option value="c" >C</option>
                            <option value="d" >D</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td>
                        Question 3 :<br>
                        The product of 9 + 2 = <br>
                        A.10<br>
                        B.11<br>
                        C.15<br>
                        D.20<br>
                    </td>
                    <td>
                        <select name="sq3" >
                            <option>--Ans--</option>
                            <option value="a" >A</option>
                            <option value="b" >B</option>
                            <option value="c" >C</option>
                            <option value="d" >D</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td>
                        Question 4 :<br>
                        Multiple of 2 * 11 = <br>
                        A.22<br>
                        B.32<br>
                        C.100<br>
                        D.21
                    </td>
                    <td>
                        <select name="sq4" >
                            <option>--Ans--</option>
                            <option value="a" >A</option>
                            <option value="b" >B</option>
                            <option value="c" >C</option>
                            <option value="d" >D</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="SUBMIT" /></td>
                </tr>
            </table>
        </form>
        <p>
            Please click <a href="index.html" >here</a> to go back.
        </p>
        </div>
    </body>
</html>

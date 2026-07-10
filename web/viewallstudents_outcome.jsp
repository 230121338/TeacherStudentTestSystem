<%-- 
    Document   : viewallstudents_outcome
    Created on : 19 May 2026, 2:31:17 PM
    Author     : ximfu
--%>

<%@page import="java.util.Date"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.util.List"%>
<%@page import="tut.ac.za.entities.Student"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%!
    private static String esc(Object value) {
        if (value == null) {
            return "";
        }
        String s = value.toString();
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': b.append("&amp;"); break;
                case '<': b.append("&lt;"); break;
                case '>': b.append("&gt;"); break;
                case '"': b.append("&quot;"); break;
                case '\'': b.append("&#39;"); break;
                default: b.append(c);
            }
        }
        return b.toString();
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>All Students Page</title>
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
        <h1>All Students</h1>
        <%
            List<Student> list = (List<Student>) request.getAttribute("list");
        %>
        <p>
            <%
                for(int i = 0 ; i < list.size() ; i++){
                    
                    Student s = list.get(i);
                    
                    SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
                    
                    String name = s.getName();
                    String results = s.getResults();
                    Double marks = s.getMarks();
                    Double perc = s.getPercentage();
                    Character q1 = s.getQuetion1();
                    Character q2 = s.getQuetion2();
                    Character q3 = s.getQuetion3();
                    Character q4 = s.getQuetion4();
                    
                    Date createDt = s.getCreationDate();
                    
                    String create = df.format(createDt);
            %>
            
            ------------------------------------------------------------------<br>          
            Name : <b><%= esc(name) %></b><br>
            Results : <b><%= esc(results) %></b><br>
            Marks : <b><%= marks %></b><br>
            Percentage : <b><%= perc %></b><br>
            Question 1 : <b><%= q1 %></b><br>
            Question 2 : <b><%= q2 %></b><br>
            Question 3 : <b><%= q3 %></b><br>
            Question 4 : <b><%= q4 %></b><br>
            Created : <b><%= create %></b><br>
            
            -----------------------------------------------------------------<br>
            
            <%
                }
            %>
        </p>
        <p>
            Please click <a href="Logout.do" >here</a> to logout.
        </p>
        </div>
    </body>
</html>

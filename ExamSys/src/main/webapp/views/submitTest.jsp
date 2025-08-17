<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Test Result</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>Test Result</h2>
    <p>Name: <strong><%= request.getAttribute("userName") %></strong></p>
    <p>Correct Answers: <strong><%= request.getAttribute("correctCount") %></strong></p>
    <p>Incorrect Answers: <strong><%= request.getAttribute("incorrectCount") %></strong></p>
    <br>
    <a href="test">Retake Test</a> | <a href="logout">Logout</a>
</body>
</html>

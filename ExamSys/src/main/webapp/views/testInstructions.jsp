<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Test Instructions</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>Test Instructions</h2>
    <p>Read the instructions carefully before starting the test:</p>
    <ul>
        <li>The test consists of multiple-choice questions.</li>
        <li>Select the correct answer for each question.</li>
        <li>Click "Start Test" to begin.</li>
    </ul>
    <form action="startTest" method="get">
        <input type="submit" value="Start Test">
    </form>
    <br>
    <a href="logout">Logout</a>
</body>
</html>

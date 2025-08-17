 <%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Shortest Path Result</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Shortest Route Result</h1>
        <p>Shortest <%= request.getAttribute("type") %>: <%= request.getAttribute("result") %></p>
        <a href="/">Go Back</a>
    </div>
</body>
</html>
 
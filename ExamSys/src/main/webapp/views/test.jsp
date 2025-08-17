<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="in.sp.main.beans.Question" %>
<%
    List<Question> questions = (List<Question>) request.getAttribute("questions");
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Test</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <h2>Online Test</h2>
    <form action="submitTest" method="post">
        <ol>
            <% for (Question question : questions) { %>
                <li>
                    <p><%= question.getQuestionText() %></p>
                    <input type="radio" name="answer_<%= question.getId() %>" value="<%= question.getOptionA() %>"> <%= question.getOptionA() %><br>
                    <input type="radio" name="answer_<%= question.getId() %>" value="<%= question.getOptionB() %>"> <%= question.getOptionB() %><br>
                    <input type="radio" name="answer_<%= question.getId() %>" value="<%= question.getOptionC() %>"> <%= question.getOptionC() %><br>
                    <input type="radio" name="answer_<%= question.getId() %>" value="<%= question.getOptionD() %>"> <%= question.getOptionD() %><br>
                </li>
            <% } %>
        </ol>
        <input type="submit" value="Submit Test">
    </form>
    <br>
    <a href="logout">Logout</a>
</body>
</html>
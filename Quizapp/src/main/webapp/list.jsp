<%@ page import="java.util.*,com.quiz.dao.QuestionDAO,com.quiz.model.Question" %>
<html>
<head>
<title>All Quiz Questions</title>
</head>
<body>

<h2>All Quiz Questions</h2>

<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Question</th>
    <th>Answer</th>
    <th>Action</th>
</tr>

<%
    List<Question> list = QuestionDAO.getAll();   // IMPORTANT
    for (Question q : list) {
%>

<tr>
    <td><%= q.getId() %></td>
    <td><%= q.getQuestion() %></td>
    <td><%= q.getAnswer() %></td>
    <td>
        <a href="edit.jsp?id=<%= q.getId() %>">Edit</a> |
        <a href="DeleteServlet?id=<%= q.getId() %>">Delete</a>
    </td>
</tr>

<%
    }
%>

</table>

</body>
</html>

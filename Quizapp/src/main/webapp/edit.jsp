<%@ page import="com.quiz.model.Question" %>

<%
    Question q = (Question) request.getAttribute("q");
%>

<h2>Edit Question</h2>

<form action="UpdateQuestionServlet" method="post">

    <input type="hidden" name="id" value="<%= q.getId() %>">

    Question:<br>
    <textarea name="question"><%= q.getQuestion() %></textarea><br><br>

    Option 1: <input type="text" name="opt1" value="<%= q.getOpt1() %>"><br>
    Option 2: <input type="text" name="opt2" value="<%= q.getOpt2() %>"><br>
    Option 3: <input type="text" name="opt3" value="<%= q.getOpt3() %>"><br>
    Option 4: <input type="text" name="opt4" value="<%= q.getOpt4() %>"><br>

    Answer: <input type="number" name="answer" value="<%= q.getAnswer() %>"><br><br>

    <input type="submit" value="Update">
</form>

package com.quiz.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.quiz.dao.QuestionDAO;

public class DeleteQuestionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        QuestionDAO.delete(id);

        resp.sendRedirect("ListQuestionServlet");
    }
}

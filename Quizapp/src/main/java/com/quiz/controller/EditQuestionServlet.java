package com.quiz.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

public class EditQuestionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        // get question details
        Question q = QuestionDAO.getById(id);

        // send to JSP
        req.setAttribute("q", q);

        RequestDispatcher rd = req.getRequestDispatcher("edit.jsp");
        rd.forward(req, resp);
    }
}

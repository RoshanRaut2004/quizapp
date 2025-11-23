package com.quiz.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

public class ListQuestionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Question> list = QuestionDAO.getAll();
        req.setAttribute("list", list);

        RequestDispatcher rd = req.getRequestDispatcher("list.jsp");
        rd.forward(req, resp);
    }
}

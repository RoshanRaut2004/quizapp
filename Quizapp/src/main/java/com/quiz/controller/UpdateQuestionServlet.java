package com.quiz.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

public class UpdateQuestionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        // Read form fields
        int id = Integer.parseInt(req.getParameter("id"));
        String question = req.getParameter("question");
        String opt1 = req.getParameter("opt1");
        String opt2 = req.getParameter("opt2");
        String opt3 = req.getParameter("opt3");
        String opt4 = req.getParameter("opt4");
        int answer = Integer.parseInt(req.getParameter("answer"));

        // Fill model
        Question q = new Question();
        q.setId(id);
        q.setQuestion(question);
        q.setOpt1(opt1);
        q.setOpt2(opt2);
        q.setOpt3(opt3);
        q.setOpt4(opt4);
        q.setAnswer(answer);

        // Update database
        QuestionDAO.update(q);

        // Redirect to list page
        resp.sendRedirect("ListQuestionServlet");
    }
}

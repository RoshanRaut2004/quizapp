package com.quiz.dao;

import java.sql.*;
import java.util.*;
import com.quiz.model.Question;

public class QuestionDAO {

    // --------------------------- DATABASE CONNECTION ---------------------------
    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/quizdb",
            "root",
            "password"        // change if needed
        );
    }

    // --------------------------- ADD QUESTION ---------------------------
    public static int add(Question q) {
        int status = 0;
        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(question,opt1,opt2,opt3,opt4,answer) VALUES(?,?,?,?,?,?)"
            );

            ps.setString(1, q.getQuestion());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getAnswer());

            status = ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // --------------------------- GET ALL QUESTIONS ---------------------------
    public static List<Question> getAll() {
        List<Question> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM questions");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuestion(rs.getString("question"));
                q.setOpt1(rs.getString("opt1"));
                q.setOpt2(rs.getString("opt2"));
                q.setOpt3(rs.getString("opt3"));
                q.setOpt4(rs.getString("opt4"));
                q.setAnswer(rs.getInt("answer"));
                list.add(q);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // --------------------------- GET BY ID ---------------------------
    public static Question getById(int id) {
        Question q = null;

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM questions WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                q = new Question();
                q.setId(rs.getInt("id"));
                q.setQuestion(rs.getString("question"));
                q.setOpt1(rs.getString("opt1"));
                q.setOpt2(rs.getString("opt2"));
                q.setOpt3(rs.getString("opt3"));
                q.setOpt4(rs.getString("opt4"));
                q.setAnswer(rs.getInt("answer"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return q;
    }

    // --------------------------- UPDATE QUESTION ---------------------------
    public static int update(Question q) {
        int status = 0;

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE questions SET question=?, opt1=?, opt2=?, opt3=?, opt4=?, answer=? WHERE id=?"
            );

            ps.setString(1, q.getQuestion());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getAnswer());
            ps.setInt(7, q.getId());

            status = ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // --------------------------- DELETE QUESTION ---------------------------
    public static int delete(int id) {
        int status = 0;

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM questions WHERE id=?");
            ps.setInt(1, id);

            status = ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}

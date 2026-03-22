package com.library;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import org.json.JSONObject;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            BufferedReader br = req.getReader();
            String json = br.readLine();

            JSONObject obj = new JSONObject(json);

            String title = obj.getString("title");
            String author = obj.getString("author");
            String category = obj.getString("category");

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books(title, author, category) VALUES (?, ?, ?)"
            );

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);

            ps.executeUpdate();

            res.getWriter().write("Success");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
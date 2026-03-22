package com.library;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/getBooks")
public class GetBooksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            JSONArray arr = new JSONArray();

            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("name", rs.getString("title"));
                obj.put("author", rs.getString("author"));
                obj.put("category", rs.getString("category"));
                obj.put("rating", 0);
                obj.put("status", "Available");

                arr.put(obj);
            }

            res.setContentType("application/json");
            res.getWriter().write(arr.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
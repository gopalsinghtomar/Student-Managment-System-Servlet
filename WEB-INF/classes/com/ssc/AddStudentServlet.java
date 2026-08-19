package com.ssc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            String mobile = request.getParameter("mobile");

            // Driver Load
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentds",
                    "root",
                    "Rajput@1234");

            // Statement Object
            Statement st = con.createStatement();

            // SQL Query
            String sql = "insert into student(name,email,course,mobile) values('"
                    + name + "','"
                    + email + "','"
                    + course + "','"
                    + mobile + "')";

            // Execute Query
            int result = st.executeUpdate(sql);

            if (result > 0) {

                out.println("<h2>Student Added Successfully</h2>");

            } else {

                out.println("<h2>Problem</h2>");

            }

            st.close();
            con.close();

        } catch (Exception e) {

            out.println("<h2>Exception : " + e.getMessage() + "</h2>");

        }

        out.close();
    }
}
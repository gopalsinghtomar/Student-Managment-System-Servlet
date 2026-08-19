package com.ssc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteStudentServlet extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

response.setContentType("text/html");
PrintWriter out = response.getWriter();

try{

String id = request.getParameter("id");

//driver
Class.forName("com.mysql.cj.jdbc.Driver");

//connection
Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/studentds",
"root",
"Rajput@1234");

//sql
String sql = "delete from student where id='"+id+"'";

//statement
PreparedStatement st = con.prepareStatement(sql);

//execute
int result = st.executeUpdate();

if(result>0){

out.println("Student Deleted Successfully");

}
else{

out.println("Problem");

}

st.close();
con.close();

}
catch(Exception e){

out.println("<h3> exception is :"+e.getMessage()+"</h3>");

}

out.close();

}
}
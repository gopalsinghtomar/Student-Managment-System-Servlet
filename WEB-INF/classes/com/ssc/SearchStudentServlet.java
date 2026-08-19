package com.ssc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SearchStudentServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)
throws ServletException,IOException{

response.setContentType("text/html");
PrintWriter out=response.getWriter();

try{

String id=request.getParameter("id");

//driver
Class.forName("com.mysql.cj.jdbc.Driver");

//connection
Connection con=DriverManager.getConnection(
"jdbc:mysql://localhost:3306/studentds",
"root",
"Rajput@1234");

//sql
String sql="select * from student where id='"+id+"'";

//statement
PreparedStatement st=con.prepareStatement(sql);

//execute
ResultSet rs=st.executeQuery();

if(rs.next()){

out.println("<h2>Student Found</h2>");

out.println("ID : "+rs.getInt("id"));
out.println("<br>");

out.println("Name : "+rs.getString("name"));
out.println("<br>");

out.println("Email : "+rs.getString("email"));
out.println("<br>");

out.println("Course : "+rs.getString("course"));
out.println("<br>");

out.println("Mobile : "+rs.getString("mobile"));

}
else{

out.println("Student Not Found");

}

st.close();
rs.close();
con.close();

}
catch(Exception e){

out.println("<h3> exception is :"+e.getMessage()+"</h3>");

}

out.close();

}
}
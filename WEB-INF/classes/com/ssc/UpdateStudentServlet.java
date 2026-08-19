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

public class UpdateStudentServlet extends HttpServlet {

protected void doGet(HttpServletRequest request,HttpServletResponse response)
throws ServletException,IOException{

response.setContentType("text/html");
PrintWriter out=response.getWriter();

try{

String id=request.getParameter("id");
String name=request.getParameter("name");
String email=request.getParameter("email");
String course=request.getParameter("course");
String mobile=request.getParameter("mobile");

//driver
Class.forName("com.mysql.cj.jdbc.Driver");

//connection
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentds","root","Rajput@1234");

//sql
String sql="update student set name='"+name+"',email='"+email+"',course='"+course+"',mobile='"+mobile+"' where id='"+id+"'";

//statement
PreparedStatement st=con.prepareStatement(sql);

//execute
int result=st.executeUpdate();

if(result>0){

out.println("Student Updated Successfully");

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
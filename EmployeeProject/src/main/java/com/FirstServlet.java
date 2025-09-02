package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public FirstServlet() {
        
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		 String id = request.getParameter("id");
	     String name = request.getParameter("name");
	     String age = request.getParameter("age");
	     String salary = request.getParameter("salary");
	     String desig = request.getParameter("desig");
		
		
		System.out.println(id);
	    System.out.println(name);
	    System.out.println(age);
	    System.out.println(salary);
	    System.out.println(desig);
	    
	    
		PrintWriter out = response.getWriter();
		out.println("<body style= text-align: center;'>");
		out.print("<h1>");
		out.println("<b>ID:</b> " + id + "<br>");
		out.println("<b>Name:</b> " + name + "<br>");
		out.println("<b>Age:</b> " + age + "<br>");
		out.println("<b>Salary:</b> " + salary + "<br>");
		out.println("<b>Designation:</b> " + desig + "<br>");
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded....!");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root", "root");
			System.out.println("Connection Established....!");
			PreparedStatement ps = con.prepareStatement("insert into Employee values(?,?,?,?,?)");
			
			ps.setString(1, id);
			ps.setString(2, name);
			ps.setString(3, age);
			ps.setString(4, salary);
			ps.setString(5, desig);
			
			ps.execute();
			ps.close();
			con.close();
			out.println("Data inserted successfully");
			
			
//			Statement stmt = con.createStatement();
//			ResultSet rs = stmt.executeQuery("Select * from Employee");
//			out.println("<h2 style='text-align:center'>Employee Records</h2>");
//            out.println("<table border='1' align='center' cellpadding='5'>");
//            out.println("<tr><th>ID</th><th>Name</th><th>Age</th><th>Salary</th><th>Designation</th></tr>");
//
//            while (rs.next()) {
//                out.println("<tr>");
//                out.println("<td>" + rs.getString(1) + "</td>");
//                out.println("<td>" + rs.getString(2) + "</td>");
//                out.println("<td>" + rs.getString(3) + "</td>");
//                out.println("<td>" + rs.getString(4) + "</td>");
//                out.println("<td>" + rs.getString(5) + "</td>");
//                out.println("</tr>");
//            }
//
//            out.println("</table>");
//
//            rs.close();
//            stmt.close();
//            con.close();
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
		
		out.print("</h1>");
		out.println("</body>");
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}

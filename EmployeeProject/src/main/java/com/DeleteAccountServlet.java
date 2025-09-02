package com;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DeleteAccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8"); // ensures emoji works
        PrintWriter out = response.getWriter();

        String accno = request.getParameter("accno");

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Delete Account</title>");
        out.println("<style>");
        out.println("body { background: linear-gradient(135deg, #89f7fe, #66a6ff); font-family: Arial, sans-serif; text-align: center; padding-top: 50px; }");
        out.println(".box { background: #fff; padding: 30px; width: 380px; margin: auto; border-radius: 15px; box-shadow: 0 6px 18px rgba(0,0,0,0.2); transition: transform 0.3s; }");
        out.println(".box:hover { transform: scale(1.05); }");
        out.println("button { background: #45b649; color: white; border: none; padding: 12px 20px; border-radius: 8px; cursor: pointer; font-size: 16px; transition: 0.3s; margin-top: 15px; }");
        out.println("button:hover { background: #388e3c; transform: scale(1.05); }");
        out.println("p { font-size: 18px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='box'>");
        out.println("<h1>Delete Account</h1>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");

            PreparedStatement ps = con.prepareStatement("DELETE FROM account WHERE accno = ?");
            ps.setInt(1, Integer.parseInt(accno));
            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<p>🗑️ Account Deleted Successfully!</p>");
            } else {
                out.println("<p>❌ Account not found!</p>");
            }

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>❌ Error: " + e.getMessage() + "</p>");
        }

        // Go to Home button
        out.println("<a href='Homepage.html' style='text-decoration:none;'>");
        out.println("<button>🏠 Go to Home</button>");
        out.println("</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}

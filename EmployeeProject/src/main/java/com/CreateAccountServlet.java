package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.*;

public class CreateAccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set UTF-8 encoding so emoji will display
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        String userid = request.getParameter("userid");
        String username = request.getParameter("username");
        String accno = request.getParameter("accno");
        String phone = request.getParameter("phone");
        String ifsc = request.getParameter("ifsc");
        String balance = request.getParameter("balance");

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'><head><meta charset='UTF-8'>");
        out.println("<title>Create Account</title>");
        // Include the same CSS as your createAccount.html
        out.println("<style>");
        out.println("body { background: linear-gradient(135deg, #89f7fe, #66a6ff); font-family: Arial, sans-serif; text-align: center; padding-top: 50px; }");
        out.println(".box { background: #fff; padding: 30px; width: 380px; margin: auto; border-radius: 15px; box-shadow: 0 6px 18px rgba(0,0,0,0.2); transition: transform 0.3s; }");
        out.println(".box:hover { transform: scale(1.05); }");
        out.println("input { padding: 12px; width: 90%; margin: 10px 0; border: 1px solid #ccc; border-radius: 6px; }");
        out.println("button { background: #007bff; color: #fff; border: none; padding: 12px 20px; border-radius: 6px; cursor: pointer; transition: 0.3s; }");
        out.println("button:hover { background: #0056b3; }");
        out.println(".success { color: green; font-size: 18px; margin-top: 15px; }");
        out.println(".error { color: red; font-size: 18px; margin-top: 15px; }");
        out.println("</style></head><body>");
        
        out.println("<div class='box'>");
        out.println("<h1>Create Account</h1>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO account (accno, userid, username, phone, ifsc, balance) VALUES (?, ?, ?, ?, ?, ?)"
            );
            ps.setInt(1, Integer.parseInt(accno));
            ps.setInt(2, Integer.parseInt(userid));
            ps.setString(3, username);
            ps.setString(4, phone);
            ps.setString(5, ifsc);
            ps.setDouble(6, Double.parseDouble(balance));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                out.println("<p class='success'>🎉 Account Created Successfully! 🎉</p>");
            } else {
                out.println("<p class='error'>❌ Failed to Create Account!</p>");
            }
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
            out.println("<p class='error'>❌ Error: " + e.getMessage() + "</p>");
        }

        out.println("<br><a href='Homepage.html' style='text-decoration:none;'><button>Go to Home 🏠</button></a>");
        out.println("</div></body></html>");
    }
}

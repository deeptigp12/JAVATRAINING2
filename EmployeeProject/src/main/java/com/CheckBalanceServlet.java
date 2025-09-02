package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.text.DecimalFormat;

import javax.servlet.ServletException;
import javax.servlet.http.*;

public class CheckBalanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        String accno = request.getParameter("accno");
        DecimalFormat df = new DecimalFormat("#,###.00");

        out.println("<body style='text-align:center; background: linear-gradient(135deg, #89f7fe, #66a6ff); font-family:Arial; padding-top:50px;'>");
        out.println("<div class='box' style='background:#fff; padding:30px; width:380px; margin:auto; border-radius:15px; box-shadow:0 6px 18px rgba(0,0,0,0.2); transition:transform 0.3s;'>");
        out.println("<h1>Account Balance</h1>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");

            PreparedStatement ps = con.prepareStatement("SELECT balance FROM account WHERE accno=?");
            ps.setInt(1, Integer.parseInt(accno));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                out.println("<p style='color:green; font-size:18px;'>💰 Current Balance: " + df.format(balance) + "</p>");
            } else {
                out.println("<p style='color:red; font-size:18px;'>❌ Account not found!</p>");
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:red; font-size:18px;'>❌ Error: " + e.getMessage() + "</p>");
        }

        out.println("<br>");
        out.println("<a href='Homepage.html' style='text-decoration:none;'>");
        out.println("<button style='background:#45b649; color:white; border:none; padding:12px 20px; border-radius:8px; cursor:pointer; font-size:16px; transition:0.3s;'>🏠 Go to Home</button>");
        out.println("</a>");
        out.println("</div></body>");
    }
}

package com.excelr;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Retrive")
public class Retrive extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();

            int sno = Integer.parseInt(req.getParameter("sno"));

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/saikrishna", "root", "Sai@123");

            String q = "SELECT * FROM Emp WHERE sno = ?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, sno);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Student Details</h2>");
                out.println("<table border='1'>");
                out.println("<tr><th>Student Number</th><th>Student Name</th><th>Marks</th><th>Department</th></tr>");
                out.println("<tr>");
                out.println("<td>" + rs.getInt("sno") + "</td>");
                out.println("<td>" + rs.getString("sname") + "</td>");
                out.println("<td>" + rs.getInt("smarks") + "</td>");
                out.println("<td>" + rs.getString("dep") + "</td>");
                out.println("</tr>");
                out.println("</table>");
            } else {
                out.println("<p>No data found for student number " + sno + "</p>");
                out.println("<a href='CRUD.html'>Go Home</a>");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

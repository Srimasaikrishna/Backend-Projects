package com.excelr;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Update")
public class Update extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();

            int sno = Integer.parseInt(req.getParameter("sno"));
            String sname = req.getParameter("sname");

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/saikrishna", "root", "Sai@123");

            // Corrected SQL query
            String q = "UPDATE Emp SET sname=? WHERE sno=?";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, sname);
            ps.setInt(2, sno);
            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h3>Data updated successfully.</h3>");
            } else {
                out.println("<h3>No record found with student number: " + sno + "</h3>");
            }

            out.println("<a href='CRUD.html'>Go Home</a>");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error: " + e.getMessage());
        }
    }
}

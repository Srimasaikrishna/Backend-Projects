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

@WebServlet("/InsertData")
public class InsertData extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			response.setContentType("text/html");
			PrintWriter pw = response.getWriter();
			
			int sno = Integer.parseInt(request.getParameter("sno"));
			String sname = request.getParameter("sname");
			int smarks = Integer.parseInt(request.getParameter("smarks"));
			String sdept = request.getParameter("sdept");
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/saikrishna", "root", "Sai@123");
			
			String query = "INSERT INTO Emp VALUES (?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, sno);
			ps.setString(2, sname);
			ps.setInt(3, smarks);
			ps.setString(4, sdept);
			ps.executeUpdate();

			pw.println("<html><body style='text-align:center; font-family:sans-serif;'>");
			pw.println("<h2 style='color:green;'>Record Inserted Successfully!</h2>");
			pw.println("<br><a href='CRUD.html' style='font-size:18px;'>Go Home</a>");
			pw.println("</body></html>");
			
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Error: " + e.getMessage());
		}
	}
}

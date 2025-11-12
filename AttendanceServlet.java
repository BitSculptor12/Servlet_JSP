import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String id = request.getParameter("studentId");
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school", "root", "your_password");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance(StudentID, Date, Status) VALUES (?, ?, ?)");
            ps.setString(1, id);
            ps.setString(2, date);
            ps.setString(3, status);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h3>Attendance recorded successfully!</h3>");
                out.println("<a href='attendance.jsp'>Add More</a>");
            } else {
                out.println("<h3 style='color:red;'>Error while saving!</h3>");
            }
            con.close();
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }

        out.close();
    }
}

package sarth;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SearchStudentServlet")
public class FindById extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String sid = req.getParameter("id");
        StudentDao sd = new StudentDao();
        Student student = null;

        try {
            student = sd.getStudent(sid);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        if (student != null) {
            req.setAttribute("stu", student);
            RequestDispatcher rd = req.getRequestDispatcher("find.jsp");
            rd.forward(req, res);
        } else {
            res.getWriter().println("<h3>No student found with ID: " + sid + "</h3>");
        }
    }
}

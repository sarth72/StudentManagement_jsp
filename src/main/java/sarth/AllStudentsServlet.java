package sarth;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AllStudentsServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        StudentDao sd = new StudentDao();
        List<Student> students=null;
		try {
			students=sd.getAllStudents();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		req.setAttribute("students",students);
		RequestDispatcher rd1 = req.getRequestDispatcher("viewAllStudent.jsp");
		rd1.forward(req, res);
	
    }
}


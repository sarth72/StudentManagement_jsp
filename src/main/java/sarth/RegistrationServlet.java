package sarth;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegistrationServlet extends HttpServlet {
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		String sid=req.getParameter("studentid");
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String course=req.getParameter("course");
		String gen=req.getParameter("gen");
		Student s=new Student(sid,name,email,course,gen);
		
		StudentDao sd=new StudentDao();
		boolean status=false;
		try {
		   status=sd.saveStudent(s);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(status) {
			out.print("<h1> connection sucessfull !! data inserted !!!</h1>");
		}
		else {
			out.print("<h1> connection failed !! data not inserted !!!!! </h1>");
		}
//		List<Student> students=null;
//		try {
//			students=sd.getAllStudents();
//		} catch (ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		req.setAttribute("students",students);
//		RequestDispatcher rd1 = req.getRequestDispatcher("viewAllStudent.jsp");
//		rd1.forward(req, res);
		
		
req.setAttribute("stu",s);
		
		
//		req.setAttribute("n",name);
//		req.setAttribute("e",email);
//		req.setAttribute("c", course);
//		req.setAttribute("g",gen);
		
		RequestDispatcher rd = req.getRequestDispatcher("view2.jsp");
		rd.forward(req, res);
		
//		out.print("<h1>Student Registeration</h1><br>Student ID   : "+sid
//				+ "<br>Name         : "+name
//				+ "<br>Email        : "+email
//				+ "<br>Gender       : "+gen
//				+ "<br>Course       : "+course);
		
	}

}

package sarth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
	public boolean saveStudent(Student s) throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/dac67","root","saMI72");
		String q = "insert into student values(?,?,?,?,?)";
		PreparedStatement pmt=con.prepareStatement(q);
		pmt.setString(1,s.getSid());
		pmt.setString(2,s.getName());
		pmt.setString(3,s.getEmail());
		pmt.setString(4,s.getCourse());
		pmt.setString(5,s.getGen());
		
		int row=pmt.executeUpdate();
		
		boolean status=false;
		
		if(row>0) {
			status=true;
		}
		return status;
		
	}


public List<Student> getAllStudents() throws SQLException, ClassNotFoundException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dac", "root", "saMI72");

    String q = "SELECT * FROM student";
    PreparedStatement pmt = con.prepareStatement(q);
    ResultSet rs = pmt.executeQuery();

    List<Student> students = new ArrayList<>();
    while (rs.next()) {
        Student s = new Student(
            rs.getString("sid"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course"),
            rs.getString("gen")
        );
        students.add(s);
    }
    return students;
}


public Student getStudent(String sid) throws SQLException, ClassNotFoundException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dac", "root", "saMI72");

    String q = "SELECT * FROM student WHERE sid = ?";
    PreparedStatement pmt = con.prepareStatement(q);
    pmt.setString(1, sid);

    Student s = null;
    var rs = pmt.executeQuery();
    if (rs.next()) {
        s = new Student(
            rs.getString("sid"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course"),
            rs.getString("gen")
        );
    }
    return s;
}


}

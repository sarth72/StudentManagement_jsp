package sarth;

public class Student {
	String sid;
	String name;
	String email;
	String course;
	String gen;
	public Student(String sid, String name, String email, String course, String gen) {
		super();
		this.sid = sid;
		this.name = name;
		this.email = email;
		this.course = course;
		this.gen = gen;
	}
	public String getSid() {
		return sid;
	}
	public void setSid(String sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getGen() {
		return gen;
	}
	public void setGen(String gen) {
		this.gen = gen;
	}
	
}

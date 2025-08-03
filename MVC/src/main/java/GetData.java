import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GetData {
	int id;
	String name;
	int marks1;
	int marks2;
	int marks3;
	
	String url = "jdbc:mysql://localhost:3306/feb";
	String user = "root";
	String password = "Mypassword";
	
	String dpath = "com.mysql.cj.jdbc.Driver";
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	PrintWriter pw = null;
	
	String sql = "select * from new_table where id=?";
	
	public GetData() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName(dpath);
			con = DriverManager.getConnection(url, user, password);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	//this where the controller gets data
	public void getStudent(int id) {
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if(rs.next()) {
				this.id = rs.getInt(1);
				this.name = rs.getString(2);
				this.marks1 = rs.getInt(3);
				this.marks2 = rs.getInt(4);
				this.marks3 = rs.getInt(5);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMarks1() {
		return marks1;
	}


	public void setMarks1(int marks1) {
		this.marks1 = marks1;
	}


	public int getMarks2() {
		return marks2;
	}


	public void setMarks2(int marks2) {
		this.marks2 = marks2;
	}


	public int getMarks3() {
		return marks3;
	}


	public void setMarks3(int marks3) {
		this.marks3 = marks3;
	}
	
	
	
}






















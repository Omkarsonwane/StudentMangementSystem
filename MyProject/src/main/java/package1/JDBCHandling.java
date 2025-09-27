package package1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCHandling {
	Connection con;
	PreparedStatement pstmt;
	
	public JDBCHandling() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Got Connection");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javadatabase1","root","1234");
			System.out.println("Got driver");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
	
	int insertStudent(Student s1) {
		int status =0;
		String query = "insert into student values(?,?,?,?)";
		
		try {
			pstmt = con.prepareStatement(query);
			
			pstmt.setInt(1, s1.getId());
			pstmt.setString(2, s1.getName());
			pstmt.setString(3, s1.getCity());
			pstmt.setString(4, s1.getEmail());
			
			status = pstmt.executeUpdate();
			con.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return status;
	}
	
	int deleteStudent(Student s1) {
		int status=0;
		String query1="delete from student where id=(?)";
		
		try {
			pstmt = con.prepareStatement(query1);
			
			pstmt.setInt(1, s1.getId());
			
			status = pstmt.executeUpdate();
			con.close();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return status;
		
	}

}

package package1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name=request.getParameter("name");
		String city=request.getParameter("city");
		String email=request.getParameter("email");
		
		PrintWriter out = response.getWriter();
		out.print(id+" "+name+" "+city+" "+email);
		
		Student s1=new Student(id, name, city, email);
		JDBCHandling jd = new JDBCHandling();
		int status =jd.insertStudent(s1);
		
		if(status == 1) {
			RequestDispatcher rd =request.getRequestDispatcher("StudentUpadateSuccess.jsp");
			rd.forward(request, response);
		}else {
			
		}
	}

}

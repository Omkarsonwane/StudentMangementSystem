package package1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/LoginValidate")
public class LoginValidate extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		out.print("<h1>I Reached</h1>");
		
		String loginName = request.getParameter("loginName");
		String password  = request.getParameter("password");
		
		out.print(loginName+password);
		System.out.println(loginName+password);
		
		if(loginName.equals("Omkar") && password.equals("1234")) {
			out.print("Welcome");
			
			RequestDispatcher rd = request.getRequestDispatcher("Success.jsp");
			rd.forward(request, response);
		}else {
			out.print("How Dare R U ?");
		}

	}

}

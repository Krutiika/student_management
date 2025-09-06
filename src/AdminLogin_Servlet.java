

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class AdminLogin_Servlet
 */
public class AdminLogin_Servlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		PrintWriter out=response.getWriter();
		String username=request.getParameter("username");
		String pass=request.getParameter("pass");		
				
		if(username.equals("admin") && pass.equals("admin"))
		{
			HttpSession session=request.getSession();
			session.setAttribute("username",username);
			response.sendRedirect("Welcome.jsp");
			
		}
		else
			{
				System.out.println("Login failed");
				response.sendRedirect("Administrator.html");
				
			}
	}

}

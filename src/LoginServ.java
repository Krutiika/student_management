

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServ extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        PrintWriter out=response.getWriter();
		
		//read data from Register_user.html
		String user_name=request.getParameter("uname");
		String pass=request.getParameter("pass");		
				
		try
		{
			//LOAD DRIVER
			Class.forName("oracle.jdbc.OracleDriver");
			
			//create connection 
			Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
			
			System.out.println("connection established");
			//create statement
			PreparedStatement ps=conn.prepareStatement("SELECT * FROM r_student WHERE USERNAME=? AND PASSWORD=?)");
			ResultSet rs=ps.executeQuery();
			//insert values at columnindex
			ps.setString(1, user_name);
			ps.setString(2, pass);
			
			
			if(rs.next())
			{
				String usr=rs.getString("uname");
				String p=rs.getString("password");
				if(usr.equals(user_name) && p.equals(pass))
				{
					RequestDispatcher rd=request.getRequestDispatcher("Home.html");
					rd.forward(request, response);
				}
			}
			else
			{
				out.println("Login failed");
				RequestDispatcher rd=request.getRequestDispatcher("Home.html");
				rd.include(request, response);
			}
			
			
			
			
			//close connection
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}

}

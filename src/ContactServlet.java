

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

/**
 * Servlet implementation class ContactServlet
 */
public class ContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ContactServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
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
		
		
		    String email=request.getParameter("email");
		    String sub=request.getParameter("sub");		
		    String msg=request.getParameter("message");
		try
		{
			//LOAD DRIVER
			Class.forName("oracle.jdbc.OracleDriver");
			
			//create connection 
			Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
			
			System.out.println("connection established");
			//create statement
			PreparedStatement ps=conn.prepareStatement("insert into contact values(?,?,?)");
			ResultSet rs=ps.executeQuery();
			//insert values at columnindex
			ps.setString(1, email);
			ps.setString(2, sub);
			ps.setString(3, msg);
			
			ps.executeUpdate();
			out.println("data inserted successfully");
			RequestDispatcher rd=request.getRequestDispatcher("Home.html");
			rd.forward(request, response);
			
           System.out.println("Saved Records");
			
			
			//close connection
			
			out.println("<html><body bgcolor=lightgreen> <h1>  <font color=lightsea><center>Values Inserted <br>In Paticular Table </center></font> </h1> </body> </html>");
			conn.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}

}

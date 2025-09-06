

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class PojectServlet
 */
public class PojectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PojectServlet() {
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
			
			
			
			String name=request.getParameter("name");
			int id=Integer.parseInt(request.getParameter("id"));
			String d=request.getParameter("date");
			String p=request.getParameter("PName");

			try
			{
				Date date = (Date) new SimpleDateFormat("yyyy-MM-dd").parse(d);
				//LOAD DRIVER
				Class.forName("oracle.jdbc.OracleDriver");
				
				//create connection 
				Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
				
				System.out.println("connection established");
				//create statement
				PreparedStatement ps=conn.prepareStatement("INSERT INTO project VALUES(?,?,?,?)");
				
				
				
				ps.setString(1, name);
				ps.setInt(2, id);
				
				ps.setDate(3, (new java.sql.Date(date.getTime())));
			
				ps.setString(4, p);
				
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

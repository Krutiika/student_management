

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class A_Servlet
 */
public class A_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public A_Servlet() {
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
			
			
			int s=Integer.parseInt(request.getParameter("Student Id"));
			String n=request.getParameter("Name");
			String d=request.getParameter("date");
			String b=request.getParameter("batch");
			
			int status=0;
					
			try
			{
				Date date = (Date) new SimpleDateFormat("yyyy-MM-dd").parse(d);
				
				//LOAD DRIVER
				Class.forName("oracle.jdbc.OracleDriver");
				
				//create connection 
				Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
				
				System.out.println("connection established");
				//create statement
				PreparedStatement ps=conn.prepareStatement("Insert into attendance values(?,?,?,?)");
				
				//insert values at columnindex
				ps.setInt(1, s);
				ps.setString(2,n);
				ps.setDate(3, (new java.sql.Date(date.getTime())));
				ps.setString(4,b);
				
		
				
				status=ps.executeUpdate();
				
				System.out.println("Saved Records");
				
				
				
				out.println("<html><body bgcolor=lightgreen> <h1>  <font color=lightsea><center>Values Inserted <br>In Paticular Table </center></font> </h1> </body> </html>");
				conn.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
			return;
		}
			
		
		
	

}

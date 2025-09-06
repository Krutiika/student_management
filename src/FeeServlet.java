

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FeeServlet
 */
public class FeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FeeServlet() {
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
		String t=(request.getParameter("Total Fee"));
		String fee=request.getParameter("Fee Paid On");
		String r=(request.getParameter("RFee"));
		String p=request.getParameter("pay");
		String b=(request.getParameter("Balance Fee"));
		int status=0;
				
		try
		{
			Date date = (Date) new SimpleDateFormat("yyyy-MM-dd").parse(fee);
			//LOAD DRIVER
			Class.forName("oracle.jdbc.OracleDriver");
			
			//create connection 
			Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
			
			System.out.println("connection established");
			//create statement
			PreparedStatement ps=conn.prepareStatement("Insert into fee values(?,?,?,?,?,?)");
			
			//insert values at columnindex
			ps.setInt(1, s);
			ps.setString(2,t);
			ps.setDate(3, (new java.sql.Date(date.getTime())));
			ps.setString(4, r);
			ps.setString(5, p);
			ps.setString(6, b);
			
			status=ps.executeUpdate();
			
			System.out.println("Saved Records");
			
			
			//close connection
			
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

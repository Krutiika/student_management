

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
 * Servlet implementation class StudentServlet
 */
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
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
		
		
		
		String name=request.getParameter("uname");
		int id=Integer.parseInt(request.getParameter("id"));
		String email=request.getParameter("email");
		String pass=request.getParameter("password");		
		String b=request.getParameter("bday");
		int mob_num=Integer.parseInt(request.getParameter("num"));
		String gender=request.getParameter("gender");
		String c_name=request.getParameter("course_name");
		String addr=request.getParameter("address");
		String duration=request.getParameter("duration");
		int t=Integer.parseInt(request.getParameter("fnum"));
		
		try
		{
			Date date = (Date) new SimpleDateFormat("yyyy-MM-dd").parse(b);
			//LOAD DRIVER
			Class.forName("oracle.jdbc.OracleDriver");
			
			//create connection 
			Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/orcl", "scott", "tiger");
			
			System.out.println("connection established");
			//create statement
			PreparedStatement ps=conn.prepareStatement("INSERT INTO STUDENTS VALUES(?,?,?,?,?,?,?,?,?,?,?)");
			
			
			
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.setString(3, email);
			ps.setString(4, pass);
			ps.setDate(5, (new java.sql.Date(date.getTime())));
			ps.setInt(6, mob_num);
			ps.setString(7, gender);
			ps.setString(8, c_name);
			ps.setString(9, addr);
			ps.setString(10, duration);
			ps.setInt(11, t);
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

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	

	

}

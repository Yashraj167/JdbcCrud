package jdbccrud;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;
import java.sql.*;
public class updateopeartion {

	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			
			// Establish the connection
			
			String url="jdbc:postgresql://localhost:5432/personcrud";
			String userName="postgres";
			String password="root";
			
			Connection con=DriverManager.getConnection(url,userName,password);
			
			Statement st=con.createStatement();
			
			String sql="update  person set name='Nikhil' where id=102";
			String sql2="update person set name ='Amey' where id=104";
			
			st.execute(sql);
			st.execute(sql2);
			con.close();
			System.out.println("Data update");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}

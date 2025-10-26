package jdbccrud;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;
import java.sql.*;   // instead of we can use this 

public class PersonInsertOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			Class.forName("org.postgresql.Driver");
			
			String url="jdbc:postgresql://localhost:5432/personcrud";
			String user="postgres";
			String password="root";
			
			Connection con=DriverManager.getConnection(url,user,password);
			Statement st=con.createStatement();
			
			String sql="INSERT INTO person VALUES" + "(104,'yash',22), " + "(105,'rohit',23), " + "(106,'jayesh',22)" ;
			
			st.execute(sql);
			
			con.close();
			System.out.println("Data inserted");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

	}

}

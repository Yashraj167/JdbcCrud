package jdbccrud;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class BatchExcecution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:postgresql://localhost:5432/personcrud";
		String username="postgres";
		String password="root";
		try(Connection con=DriverManager.getConnection(url,username,password);)
		{
			Statement st=con.createStatement();
			System.out.println(con);
			String sqlInsert="INSERT into person values(301,'sham',36)";
			st.addBatch(sqlInsert);
			
		
			String sqlInsert1="INSERT into person values(302,'ajay',28)";
		    st.addBatch(sqlInsert1);
		    
		    String sqlInsert2="INSERT into person values(303,'jay',35)";
		    st.addBatch(sqlInsert2);
		    
		    
		    //execute query
		    
		    st.executeBatch();
		    System.out.println("batch is execute");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}

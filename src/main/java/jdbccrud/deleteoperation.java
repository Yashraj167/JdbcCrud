package jdbccrud;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;

import java.sql.*;
public class deleteoperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try
        {
        	Class.forName("org.postgresql.Driver");
        	
        	String url="jdbc:postgresql://localhost:5432/personcrud";
        	String userName="postgres";
        	String password="root";
        	
        	Connection con=DriverManager.getConnection(url,userName,password);
        	
        	Statement st=con.createStatement();
        	
        	String sql="delete from  person where id=106";
        	st.execute(sql);
        	con.close();
			System.out.println("Data update");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
	}

}

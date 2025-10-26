package jdbccrud;
//import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DynamicData {

	public static void main(String[] args) 
	{
		
		// TODO Auto-generated method stub
		
		try
		{
			
             String url="jdbc:postgresql://localhost:5432/personcrud?user=postgres&password=root";
			
			 Connection con=DriverManager.getConnection(url);
			
			 System.out.println("connection :" + con);
			
			// crete a stetement
			String sql="INSERT INTO person values(?,?,?)";
			PreparedStatement st=con.prepareStatement(sql);
			Scanner sc=new Scanner(System.in);
			System.out.println("Entere the  count ");
			int count=sc.nextInt();
			for(int i=1;i<=count;i++)
			{
				System.out.println("enter id");
				int id=sc.nextInt();
				sc.nextLine();
				System.out.println("enter name");
				String name=sc.nextLine();
				System.out.println("Enter the age");
				int age=sc.nextInt();
				
				st.setInt(1,id);
				st.setString(2, name);
				st.setInt(3, age);
				
				st.execute();
				System.out.println(i + " Data insert");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
		
}

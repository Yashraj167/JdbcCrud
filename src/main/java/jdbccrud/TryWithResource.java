package jdbccrud;
import java.io.IOException;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.util.Scanner;
//
//public class TryWithResource {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		String url="jdbc:postgresql://localhost:5432/personcrud";
//		String username="postgres";
//		String password="root";
//		try(Connection con =DriverManager.getConnection(url,username,password);)
//		{
//			Scanner sc=new Scanner(System.in);
//			System.out.println(con);
//			String sql="INSERT INTo person VALUES(?,?,?)";
//			PreparedStatement st=con.prepareStatement(sql);
//			System.out.println("Enter the id");
//			int id=sc.nextInt();
//			sc.nextLine();
//			System.out.println("Enter name");
//			String name=sc.nextLine();
//			System.out.println("Enter the age");
//			int age=sc.nextInt();
//			
//			st.setInt(1,id);
//			st.setString(2,name);
//			st.setInt(3, age);
//			st.execute();
//			System.out.println("Insert the data");
//		
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
//
//
//	}
//	
//}

//try with Resource

class TryWithResource 
{
	public static void main(String[]args)
	{
		try(Person obj=new Person();)
		{
			System.out.println("try block");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
class Person implements AutoCloseable
{
//	@override
	public void close()throws IOException
	{
		System.out.println("closing the person");
	}
}

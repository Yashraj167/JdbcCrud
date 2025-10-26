package jdbccrud;
import java.sql.*;
class readOperation
{
	public static void main(String[]args)
	{
		try
		{
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5432/personcrud?user=postgres&password=root";
			Connection con=DriverManager.getConnection(url);
			
			Statement st=con.createStatement();
			String sql="select * from  person";
			st.execute(sql);
			ResultSet rs=st.getResultSet();
			while(rs.next())
			{
				int id=rs.getInt(1);
				String name=rs.getString(2);
				int age=rs.getInt(3);
				
				System.out.println("id " + id + " name " + name + " age " + age);
				
				con.close();
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
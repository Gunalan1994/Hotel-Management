import java.sql.*;
import java.util.Scanner;
public class HotelMain 
{
	static String url="jdbc:mysql://localhost:3306/hotel?user=root&password=Gunalan2004@"; 
	public static void main(String[] args) 
	{
		try 
		{
			Scanner scn=new Scanner(System.in);
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url);
			while(true)
			{
				System.out.println("1.Insert\n2.Update\n3.Delete\n4.GetSecific\n5.Get All\n6.Exit");
				System.out.println("enter choice : ");
				int choice=scn.nextInt();
				if(choice==6)
				{
					System.out.println("Successfully Exited");
					con.close();
					break;
				}
				switch(choice)
				{
					case 1:HotelDAO.add(con,scn);
					       break;
					case 2:HotelDAO.update(con,scn);
				           break;
					case 3:HotelDAO.delete(con,scn);
				           break;
					case 4:HotelDAO.getByName(con,scn);
				           break;
					case 5:HotelDAO.get(con,scn);
				           break;
				    default:System.out.println("invalid choice");
					
				}

			}				
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}

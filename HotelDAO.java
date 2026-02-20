import java.util.Scanner;
import java.sql.*;
public class HotelDAO 
{
	public static void add(Connection con,Scanner scn)
	{
		System.out.println("enter id : ");
		int id=scn.nextInt();
		System.out.println("enter room number : ");
		int room_no=scn.nextInt();
		System.out.println("enter name : ");
		
		
		
		
		String name=scn.next();
		System.out.println("enter number : ");
		String number=scn.next();
		String query="insert into hotel(id,room_no,name,number,date) values(?,?,?,?,?)";
		try 
		{
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,id);
			st.setInt(2, room_no);
			st.setString(3,name);
			st.setString(4,number);
			Timestamp ts=new Timestamp(System.currentTimeMillis());
			st.setTimestamp(5,ts);
			int val=st.executeUpdate();
			System.out.println(val+" data is inserted");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	public static void update(Connection con,Scanner scn)
	{
		System.out.println("enter name : ");
		String name=scn.next();
		System.out.println("enter id : ");
		int id=scn.nextInt();
		String query="update hotel set name=? where id=?";
		try 
		{
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,name);
			st.setInt(2,id);
			int val=st.executeUpdate();
			System.out.println(val+" data is updated");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	public static void delete(Connection con,Scanner scn)
	{
		System.out.println("enter id : ");
		int id=scn.nextInt();
		String query="delete from hotel where id=?";
		try 
		{
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,id);
			int val=st.executeUpdate();
			System.out.println(val+" data is deleted");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	public static void getByName(Connection con,Scanner scn)
	{
		System.out.println("enter name : ");
		String name=scn.next();
		String query="select * from hotel where name=?";
		try 
		{
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,name);
			ResultSet rs=st.executeQuery();
			System.out.println("ID\tROOM_NO\t\tNAME\t\tNUMBER\t\t\tDATE");
			System.out.println("-----------------------------------------------------------------------------");
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+"\t"+rs.getInt(2)+"\t\t"+rs.getString(3)+"\t\t"+rs.getString(4)+"\t"+rs.getTimestamp(5));
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	public static void get(Connection con,Scanner scn)
	{
		String query="select * from hotel";
		try 
		{
			PreparedStatement st=con.prepareStatement(query);
			ResultSet rs=st.executeQuery();
			System.out.println("ID\tROOM_NO\t\tNAME\t\tNUMBER\t\t\tDATE");
			System.out.println("---------------------------------------------------------------------------");
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+"\t"+rs.getInt(2)+"\t\t"+rs.getString(3)+"\t\t"+rs.getString(4)+"\t"+rs.getTimestamp(5));
			}
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}

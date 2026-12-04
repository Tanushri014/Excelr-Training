package day29;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class SelectQuery {

	public static void main(String[] args) throws Exception{
		Connection con=DBConnection.getConnection();
		Scanner sc=new Scanner(System.in);
		//take input to insert in students table
		
		String query="select id,name from student;";
		
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+","+rs.getString(2));
		
		
		

		}

con.close();

	}

}

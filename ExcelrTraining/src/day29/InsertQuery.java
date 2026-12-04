package day29;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class InsertQuery {

	public static void main(String[] args) throws Exception {
		Connection con=DBConnection.getConnection();
		Scanner sc=new Scanner(System.in);
		//take input to insert in students table
		
		System.out.println("enter id:");
		int id=sc.nextInt();
		
		System.out.println("Enter name :");
		String name=sc.next();
		
		String query="insert into student values(?,?);";
		
		PreparedStatement pstmt=con.prepareStatement(query);
		pstmt.setInt(1,id);
		pstmt.setString(2,name);
		
		int rows=pstmt.executeUpdate();
		if(rows>=1) {
			System.out.println("Record inserted successfully!!!");

		}
		
pstmt.close();
con.close();
	}

}

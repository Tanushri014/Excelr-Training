package day29;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteDynamic {
	public static void main(String[] args) throws Exception {
		Connection con=DBConnection.getConnection();
		Scanner sc=new Scanner(System.in);
		//take input to insert in students table
		
		System.out.println("enter id:");
		int id=sc.nextInt();
		
		
		String query="delete from student where id=?;";
		
		PreparedStatement pstmt=con.prepareStatement(query);
		pstmt.setInt(1,id);
		
		
		int rows=pstmt.executeUpdate();
		if(rows>=1) {
			System.out.println("Record deleted successfully!!!");

		}
		
pstmt.close();
con.close();
	}

}

package day29;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertBatch {

	//dynamic insertion ---batch is used to execute multiple queries at once .
	public static void main(String[] args) throws Exception{
		//executebatch returns the array of execuated rows .
		Connection con=DBConnection.getConnection();
		Scanner sc=new Scanner(System.in);
		
		String query="insert into student values(?,?);";
		
		PreparedStatement pstmt=con.prepareStatement(query);
		
		//take input to insert in students table
		for(int i=0;i<3;i++) {
			System.out.println("enter id:");
			int id=sc.nextInt();
			
			System.out.println("Enter name :");
			String name=sc.next();
			
			
			pstmt.setInt(1,id);
			pstmt.setString(2,name);
			
			pstmt.addBatch();
		}
		
		
		int rowsBatch[]=pstmt.executeBatch();
		if(rowsBatch.length>=1) {
			System.out.println("Record inserted successfully!!!");

		}
		
pstmt.close();
con.close();

	}

}

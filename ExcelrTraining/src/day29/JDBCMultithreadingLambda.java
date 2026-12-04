package day29;

import java.sql.Connection;
import java.sql.Statement;

public class JDBCMultithreadingLambda {

	public static void main(String[] args) throws InterruptedException {
		Thread Current_thread=null;
		
		Current_thread=new Thread(()->{
			
			try
			{
			Connection con = DBConnection.getConnection();
			String query1="insert into student values(91,'Jerry')";
			String query2="insert into student values(92,'Jerry')";
			
			Statement st=con.createStatement();
			
			st.addBatch(query1);
			st.addBatch(query2);
			
																	
			int rows[]=st.executeBatch();					
			
			if(rows.length>=1)
				System.out.println(rows.length + " records inserted");
			
			
			st.close();
			con.close();
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			
		});
		Current_thread.start();
		
Current_thread=new Thread(()->{
			
			try
			{
			Connection con = DBConnection.getConnection();
			String query1="insert into student values(81,'naina')";
			String query2="insert into student values(82,'naina')";
			
			Statement st=con.createStatement();
			
			st.addBatch(query1);
			st.addBatch(query2);
			
																	
			int rows[]=st.executeBatch();					
			
			if(rows.length>=1)
				System.out.println(rows.length + " records inserted");
			
			
			st.close();
			con.close();
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			
		});
		
		
Current_thread.start();
	}

}

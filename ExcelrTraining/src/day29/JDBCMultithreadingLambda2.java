package day29;

import java.sql.Connection;
import java.sql.Statement;

public class JDBCMultithreadingLambda2 {
//using lambda function
	public static void main(String[] args) throws InterruptedException {
		Runnable r1=()->{
			try
			{
			Connection con = DBConnection.getConnection();
			String query1="insert into student values(111,'Tom')";
			String query2="insert into student values(112,'Tom')";
			String query3="insert into student values(113,'Tom')";
			String query4="insert into student values(114,'Tom')";
			String query5="insert into student values(115,'Tom')";
			
			
			Statement st=con.createStatement();
			
			st.addBatch(query1);
			st.addBatch(query2);
			st.addBatch(query3);
			st.addBatch(query4);
			st.addBatch(query5);
																	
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
			
		};
Runnable r2=()->{
	try
	{
	Connection con = DBConnection.getConnection();
	String query1="insert into student values(221,'Nobita')";
	String query2="insert into student values(222,'Nobita')";
	String query3="insert into student values(223,'Nobita')";
	String query4="insert into student values(224,'Nobita')";
	String query5="insert into student values(225,'Nobita')";
	
	
	Statement st=con.createStatement();
	
	st.addBatch(query1);
	st.addBatch(query2);
	st.addBatch(query3);
	st.addBatch(query4);
	st.addBatch(query5);
															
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

			
		};

Runnable r3=()->{
	try
	{
	Connection con = DBConnection.getConnection();
	String query1="insert into student values(331,'Jerry')";
	String query2="insert into student values(332,'Jerry')";
	String query3="insert into student values(333,'Jerry')";
	String query4="insert into student values(334,'Jerry')";
	String query5="insert into student values(335,'Jerry')";
	
	Statement st=con.createStatement();
	
	st.addBatch(query1);
	st.addBatch(query2);
	st.addBatch(query3);
	st.addBatch(query4);
	st.addBatch(query5);
															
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
	
};
		Thread tx=null;
		tx=new Thread(r1);
		tx.start();
		
		tx=new Thread(r2);
		tx.start();
		
		tx=new Thread(r3);
		tx.start();

	}

}

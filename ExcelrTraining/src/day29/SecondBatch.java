package day29;

import java.sql.Connection;
import java.sql.Statement;

public class SecondBatch implements Runnable{
@Override
	public void run() {
	try
	{
	Connection con = DBConnection.getConnection();
	String query1="insert into student values(21,'Tom')";
	String query2="insert into student values(22,'Tom')";
	String query3="insert into student values(23,'Tom')";
	String query4="insert into student values(24,'Tom')";
	String query5="insert into student values(25,'Tom')";
	
	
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
	}

}

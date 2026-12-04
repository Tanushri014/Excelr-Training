package day29;

import java.sql.Connection;
import java.sql.Statement;

public class FirstBatch implements Runnable{
@Override
	public void run() {
	try
	{
	Connection con = DBConnection.getConnection();
	String query1="insert into student values(11,'Jerry')";
	String query2="insert into student values(12,'Jerry')";
	String query3="insert into student values(13,'Jerry')";
	String query4="insert into student values(14,'Jerry')";
	String query5="insert into student values(15,'Jerry')";
	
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

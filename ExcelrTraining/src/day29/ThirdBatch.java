package day29;

import java.sql.Connection;
import java.sql.Statement;

public class ThirdBatch implements Runnable{
@Override
	public void run() {
	try
	{
	Connection con = DBConnection.getConnection();
	String query1="insert into student values(31,'Tom')";
	String query2="insert into student values(32,'Tom')";
	String query3="insert into student values(33,'Tom')";
	String query4="insert into student values(34,'Tom')";
	String query5="insert into student values(35,'Tom')";
	
	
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

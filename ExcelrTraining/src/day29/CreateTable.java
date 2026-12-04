package day29;

import java.sql.Connection;
import java.sql.Statement;


public class CreateTable {

	public static void main(String[] args) throws Exception{
		Connection con=DBConnection.getConnection();
		String query="create table student(id int primary key,name varchar(20) not null);";
		Statement stmt=con.createStatement();
		
stmt.executeUpdate(query);
System.out.println("Table Created successfully!!!");

con.close();

	}

}

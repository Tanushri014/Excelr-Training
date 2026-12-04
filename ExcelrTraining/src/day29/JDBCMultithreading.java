package day29;

public class JDBCMultithreading {

	public static void main(String[] args) throws InterruptedException {
		Thread Current_thread=null;
		
		FirstBatch thread1=new FirstBatch();
		Current_thread=new Thread(thread1);
		Current_thread.start();
		Current_thread.join();
		
		SecondBatch thread2=new SecondBatch();
		Current_thread=new Thread(thread2);
		Current_thread.start();
		Current_thread.join();
		
		ThirdBatch thread3=new ThirdBatch();
		Current_thread=new Thread(thread3);
		Current_thread.start();
		

	}

}

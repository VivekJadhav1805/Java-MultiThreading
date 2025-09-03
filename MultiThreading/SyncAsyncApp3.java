import java.util.*;
class Table
{
   public synchronized  void showTable(int x)
   {
		try
		{
			for(int i=1; i<=10; i++)
			{  
				System.out.printf("%d X %d  = %d\n",i,x,i*x);
	            if(i==5)
				{ 
					wait(); //waiting for 1 minute 
				}
				Thread.sleep(1000);
			}
		}
		
		catch(Exception ex)
		{ 
			System.out.println("Error is  "+ex);
		}
	}
	public synchronized void recallThread()
	{
	    try
		{ 
		   notifyAll();
		}
		catch(Exception ex)
		{   
		    System.out.println("Error is  "+ex);
		}
	}
}
class Two extends Thread
{
	Table table;
	void setTable(Table table)
	{  
		this.table=table;
	}
	public void run()
	{ 
		table.showTable(2);
	}
}
class Three extends Thread
{
	Table table;
	void setTable(Table table)
	{  
		this.table=table;
	}
	public void run()
	{  
	table.showTable(3);
	}
}
public class SyncAsyncApp3
{
    public static void main(String x[])
	{
	    Table t1 = new Table();
		Two tw =new Two();
		tw.setTable(t1);
		tw.start();
		Three th = new Three();
		  th.setTable(t1);
		  th.start();
		  
		  do
		  {
			Scanner xyz  = new Scanner(System.in);
			String msg=xyz.nextLine();
			if(msg.equals("restart"))
			{
				t1.recallThread(); 
			}
			if(msg.equals("stop"))
			{
				System.exit(0);
			}
		}
		while(true); //infinite loop 
	}
}


/*

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac SyncAsyncApp3.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java SyncAsyncApp3
1 X 2  = 2
2 X 2  = 4
3 X 2  = 6
4 X 2  = 8
5 X 2  = 10
1 X 3  = 3
2 X 3  = 6
3 X 3  = 9
4 X 3  = 12
5 X 3  = 15
restart
6 X 2  = 12
7 X 2  = 14
8 X 2  = 16
9 X 2  = 18
10 X 2  = 20
6 X 3  = 18
7 X 3  = 21
8 X 3  = 24
9 X 3  = 27
10 X 3  = 30

*/
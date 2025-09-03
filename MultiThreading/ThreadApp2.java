/*

Example: Suppose consider we have Two threads and first thread has 10 second 
waiting period and second thread has 1 second waiting period so by default 
JVM execute first thread and second in waiting of first and first in waiting
of second but we want to execute second thread when first thread is finish even first thread waiting period.

*/


import java.util.*;
class F extends Thread
{
	public void run()
	{
		try
		{
			for(int i=1; i<=5; i++)
			{
				System.out.println("First Thread is:"+i);
				Thread.sleep(10000);
			}
		}
	
		catch(Exception ex)
		{
			System.out.print("Error is" +ex);
		}
	}
}

class S extends Thread
{
	public void run()
	{
		try
		{
			for(int i=1; i<=20; i++)
			{
				System.out.println("Second Thread is:"+i);
				Thread.sleep(1000);
			}
		}
		
		catch(Exception ex)
		{
			System.out.print("Error is" +ex);
		}
	}
}



public class ThreadApp2
{
	public static void main(String x[])throws InterruptedException 
	{
		F f1=new F();
		f1.start();
			f1.join();
		
		S s1=new S();
		s1.start();
	}
}


/*

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac ThreadApp2.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java ThreadApp2
First Thread is:1
First Thread is:2
First Thread is:3
First Thread is:4
First Thread is:5
Second Thread is:1
Second Thread is:2
Second Thread is:3
Second Thread is:4
Second Thread is:5
Second Thread is:6
Second Thread is:7
Second Thread is:8
Second Thread is:9
Second Thread is:10
Second Thread is:11
Second Thread is:12
Second Thread is:13
Second Thread is:14
Second Thread is:15
Second Thread is:16
Second Thread is:17
Second Thread is:18
Second Thread is:19
Second Thread is:20

*/
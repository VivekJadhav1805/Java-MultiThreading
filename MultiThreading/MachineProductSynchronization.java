/*

task 2:
	You have to provide two product count in MachineOne and MachineTwo and
		both Machine should devlop the product simultaneously and every product 
		devlopment has 5 secoond time and product name should from.
		MachineOneprod1
		MachineOneprod2
		MachineOneprod3
		.......
		.......
		MachineOneprod10
		
		MachineTwoprod1
		MachineTwoprod2
		.......
		.......
		MachineTwoprod10
		

*/


import java.util.*;
class Product
{
	private int id;
	private String name;
	
	public Product(int id,String name)
	{
		this.id=id;
		this.name=name;
	} 
	
	public String getName()
	{
		return name;
	}
}


class MachineOne extends Thread
{
	private Product[] p;
	public synchronized void setProduct(Product...p)
	{
		this.p = p;
	}
	public void run()
	{
		for(int i=1; i<=10; i++)
		{
			try
			{
				Thread.sleep(500);
				System.out.println("MachineOneProd" +i);
			}
			catch(Exception ex)
			{
				System.out.println("Error is" +ex);
			}
		}
	}
}

class MachineTwo extends Thread
{
	private Product[] p;
	public synchronized void setProduct(Product...p)
	{
		this.p = p;
	}
	public void run()
	{
		for(int i=1; i<=10; i++)
		{
			try
			{
				Thread.sleep(500);
				System.out.println("MachineTwoProd" +i);
			}
			catch(Exception ex)
			{
				System.out.println("Error is" +ex);
			}
		}
	}
}


public class MachineProductSynchronization
{
	public static void main(String x[])
	{
		Product p1=new Product(1,"prod1");
		Product p2=new Product(2,"prod2");
		
		MachineOne mo=new MachineOne();
		mo.setProduct(p1,p2);
		mo.start();
		try
		{
			mo.join();
		}
		catch(Exception ex)
		{
			System.out.println("Error is" +ex);
		}
		
		
		MachineTwo mt=new MachineTwo();
		mt.setProduct(p1,p2);
		mt.start();
	}
}



/*


D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac MachineProductSynchronization.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java MachineProductSynchronization
MachineOneProd1
MachineOneProd2
MachineOneProd3
MachineOneProd4
MachineOneProd5
MachineOneProd6
MachineOneProd7
MachineOneProd8
MachineOneProd9
MachineOneProd10
MachineTwoProd1
MachineTwoProd2
MachineTwoProd3
MachineTwoProd4
MachineTwoProd5
MachineTwoProd6
MachineTwoProd7
MachineTwoProd8
MachineTwoProd9
MachineTwoProd10

*/

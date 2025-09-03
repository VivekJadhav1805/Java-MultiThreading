/*

Task:1
		You have to provide two product count in MachineOne and MachineTwo and
		both Machine should devlop the product simultaneously and every product 
		devlopment has 5 secoond time and product name should from.
		MachineTwoprod1
		MachineOneprod1
		MachineOneprod2
		MachineTwoprod2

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
	public void setProduct(Product...p)
	{
		this.p = p;
	}
	public void run()
	{
		for(Product Product:p)
		{
			try
			{
				Thread.sleep(5000);
				System.out.println("MachineOne" +Product.getName());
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
	public void setProduct(Product...p)
	{
		this.p = p;
	}
	public void run()
	{
		for(Product Product:p)
		{
			try
			{
				Thread.sleep(5000);
				System.out.println("MachineTwo" +Product.getName());
			}
			catch(Exception ex)
			{
				System.out.println("Error is" +ex);
			}
		}
	}
}


public class MachineProduct
{
	public static void main(String x[])
	{
		Product p1=new Product(1,"prod1");
		Product p2=new Product(2,"prod2");

		MachineOne mo=new MachineOne();
		MachineTwo mt=new MachineTwo();
		mo.setProduct(p1,p2);
		mt.setProduct(p1,p2);
		mo.start();
		mt.start();
	}
}



/*
Outpur:-

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac MachineProduct.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java MachineProduct
MachineTwoprod1
MachineOneprod1
MachineOneprod2
MachineTwoprod2
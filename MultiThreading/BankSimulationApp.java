/*

Example3:
Scenario Overview: We have a bank account class where multiple threads are trying to
access and modify the balance by performing deposit and withdrawal operations.
We need to ensure thread safety when these operations are happening concurrently.

Program Steps:
1.Create a BankAccount Class: This class will have methods for deposit and withdrawal. We'll make these methods synchronized to avoid race conditions.
2.Create a Task Class: This class will represent the deposit/withdrawal operation. It will implement the Runnable interface.
3.Run the Application: We'll create multiple threads to simulate concurrent deposits and withdrawals on the same bank account.

*/


import java.util.*;
class BankAccount
{
	private int balance;
	
	public BankAccount(int initialBalance)
	{
		this.balance = initialBalance;
	}
	 
	public synchronized void deposit(int amount)
	{
		balance += amount;
		System.out.println(Thread.currentThread().getName() +"deposite" + amount + ". new balance:" + balance);
	}
	
	public synchronized void withdraw(int amount)
	{
		if(balance >= amount)
		{
			balance -= amount;
			System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ". New balance: " + balance);
        } 
		else 
		{
            System.out.println(Thread.currentThread().getName() + " attempted to withdraw " + amount + " but insufficient funds. Balance: " + balance);
        }
	}
}

class BankTask implements Runnable
{
	private BankAccount account;
	private boolean isDeposit;
	private int amount;
	
	public BankTask(BankAccount account, boolean isDeposit,int amount)
	{
		this.account = account;
		this.isDeposit = isDeposit;
		this. amount = amount;
	}
	
	@Override
	public void run()
	{
		if(isDeposit)
		{
			account.deposit(amount);
		}
		else
		{
			account.withdraw(amount);
		}
	}
}



public class BankSimulationApp
{
	public static void main(String x[])
	{
		BankAccount account =  new BankAccount(2000);
		
		Thread t1=new Thread(new BankTask(account,false,500),"Thread-1");
		Thread t2=new Thread(new BankTask(account,true,200),"Thread-2");
		Thread t3=new Thread(new BankTask(account,false,1500),"Thread-3");
		Thread t4=new Thread(new BankTask(account,true,400),"Thread-4");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}
}


/*

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac BankSimulationApp.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java BankSimulationApp
Thread-1 withdrew 500. New balance: 1500
Thread-4deposite300. new balance:1800
Thread-2deposite200. new balance:2000
Thread-3 withdrew 1500. New balance: 500

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>javac BankSimulationApp.java

D:\JAVA FULL-STACK_NOTES\Java_Core\12.Chapter\MultiThreading>java BankSimulationApp
Thread-1 withdrew 500. New balance: 1500
Thread-2deposite200. new balance:1700
Thread-4deposite400. new balance:2100
Thread-3 withdrew 1500. New balance: 600

*/
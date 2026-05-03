package com.tns.ThreadsExample;

public class ChildThread extends Thread
{
private int n;
private String msg;

public  ChildThread(int n, String msg)
{
	this.n= n;//5
	this.msg= msg;//hello
}

public void run()
{
	for (int i= 1; i<=n;i++)
	{
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			System.err.println("Thread interrupted: " + e.getMessage());
		}
		System.out.println(msg + i + " " + Thread.currentThread().getName());
	}
}

}

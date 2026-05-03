package com.tns.ThreadsExample;

public class ThreadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				ChildThread obj = new ChildThread(5,"hello");
				ChildThread obj1 = new ChildThread(10,"hello world");
				
				obj.start();
			
				obj1.start();
				
				System.out.println("-----end main-----------");

	}

}

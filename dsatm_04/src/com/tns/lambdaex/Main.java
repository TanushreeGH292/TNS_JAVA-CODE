package com.tns.lambdaex;

public class Main {

	public static void main(String[] args) {
		Message m = (name)->{
			System.out.println("rahul");
		};
		m.greet("rahul");
	}

}

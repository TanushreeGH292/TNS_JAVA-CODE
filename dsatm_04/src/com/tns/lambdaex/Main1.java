package com.tns.lambdaex;

public class Main1{

	public static void main(String[] args) {
	  //()->{statments;}
		//lamda function
	IStatement	s=()->{
			return "Hello world";
		};
		System.out.println(s.show());
		
	}
	}
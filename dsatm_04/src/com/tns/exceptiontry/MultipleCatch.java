package com.tns.exceptiontry;

public class MultipleCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a=10;
			int b=0;
			int result =a/b;// arithmetic 
			int arr[]= new int [5];
			 arr[10]=50;// array index 
			
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("the exception is Arithmetic"+e.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e )
		
		{
			System.out.println("the exception is Array"+e.getMessage());
		}
		catch(Exception e)
		{
			System.out.println("if the exception is not caught");
		}
		
		System.out.println("program continues");
	}
	

	}


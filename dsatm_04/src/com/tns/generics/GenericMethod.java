package com.tns.generics;

public class GenericMethod 
{
	public<E> void displayArrayElements(E[] element)
	{
		for(E arr: element)
		{
			System.out.println("element is: " + arr);
		}
	}

}
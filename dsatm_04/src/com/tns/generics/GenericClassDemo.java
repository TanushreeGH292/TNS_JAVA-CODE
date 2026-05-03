package com.tns.generics;

public class GenericClassDemo {

	public static void main(String[] args) {
		GenericClass<String> obj = new GenericClass<String>();
		obj.setData("hello");
		System.out.println(obj.getData());
		
		GenericClass<Integer> obj1= new GenericClass<Integer>();
		obj1.setData(10);
		System.out.println(obj1.getData());

	}

}
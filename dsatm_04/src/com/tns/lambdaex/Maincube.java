package com.tns.lambdaex;

public class Maincube {

	public static void main(String[] args) {
		Cube c=(a)->{
			return (a*a*a);
		};
		System.out.println(c.calculate(5));

	}
}
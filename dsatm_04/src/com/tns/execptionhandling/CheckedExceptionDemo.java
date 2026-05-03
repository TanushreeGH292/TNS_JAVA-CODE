package com.tns.execptionhandling;
import java.io.IOException;

public class CheckedExceptionDemo {
	

		public static void main(String[] args) {
			try {
				String str= CheckedExecption.acceptText();
				System.out.println("Your string is " + str);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

	}


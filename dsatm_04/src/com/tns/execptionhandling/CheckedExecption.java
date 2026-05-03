package com.tns.execptionhandling;

	import java.io.BufferedReader;
	import java.io.IOException;
	import java.io.InputStreamReader;

	public class CheckedExecption {
		static String acceptText() throws IOException
		{
			BufferedReader br;
			InputStreamReader isr = new InputStreamReader(System.in);
			br = new BufferedReader(isr);
			System.out.println("eneter the string");
			String str=br.readLine();
			return str;

		}
		
	}


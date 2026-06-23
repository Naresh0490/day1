package com.bridge;

public class Program4 {

	public static void main(String[] args) 
	{
		int sum=0;
		int invalidCount=0;
		for(String arg:args)
		{
			try
			{
				int num = Integer.parseInt(arg);
				sum+=num;
			}
			catch(NumberFormatException e)
			{
				invalidCount++;
			}
		}
		System.out.println("SUM IS: "+sum);
		System.out.println("INVALID COUNT: "+invalidCount);
			
			
	}

}

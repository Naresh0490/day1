package com.bridge;

import java.util.Scanner;

public class Program7 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int year=scanner.nextInt();
		leafYear(year);
	}
	public static void leafYear(int year)
	{
		if((year%4==0 )|| (year%400==0) && (year%100!=0))
		{
			System.out.println("Leap-Year");
		}
		else
		{
			System.out.println("Not a leap year");
		}
	}

}

package com.bridge;

import java.util.Scanner;

public class Program3 {

	public static void main(String[] args) 
	{
		String s1="Java";
		String s2="Java";
		if(s1==s2)
		{
			System.out.println("Both s1 and s2 Strings are equal");
		}
		else
		{
			System.out.println("Strings are not equal");
		}
		String s3=new String("Java");
		String s4=new String("Java");
		if(s3.equals(s4))
		{
			System.out.println("Both Strings are equal");
		}
		else
		{
			System.out.println("Strings are not equal");
		}
	}

}

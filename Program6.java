package com.bridge;
class Demo1
{
	static int a;
	static 
	{
		a=20;
		System.out.println("Inside static block");
	}
	public static void print()
	{
		System.out.println(a);
	}
}

public class Program6 {

	public static void main(String[] args) 
	{
		Demo1 d = new Demo1();
		d.print();
	}

}

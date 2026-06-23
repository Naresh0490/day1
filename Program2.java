package com.bridge;
class Demo
{
	byte a;
	short b;
	int c;
	float d;
	double e;
	char f;
	boolean g;
}

public class Program2 {

	public static void main(String[] args) 
	{
		Demo d = new Demo();
		System.out.println("Byte Default Value: "+d.a);
		System.out.println("Short Default Value: "+d.b);
		System.out.println("Int Default Value: "+d.c);
		System.out.println("Float Default Value: "+d.d);
		System.out.println("Double Default Value: "+d.e);
		System.out.println("Char Default Value: "+d.f);
		System.out.println("Boolean Default Value: "+d.g);
	}

}

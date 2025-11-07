package assignments;

public class AccessSpecWithinClass 
{
	public static void method1()
	{
		System.out.println("public method");
	}
	protected static void method2()
	{
		System.out.println("protected method");
	}
	static void method3()
	{
		System.out.println("default method");
	}
	private static void method4()
	{
		System.out.println("private method");
	}
	public static void main(String[] args) 
	{
		method1();
		method2();
		method3();
		method4();
	}

}

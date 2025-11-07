package assignments;
class SuperClass
{
	SuperClass()
	{
		this(20);
		System.out.println("constructor 1");
	}
	SuperClass(int a)
	{
		System.out.println("constructor 2");
	}
}
public class SuperAndThisCalling extends SuperClass
{
	SuperAndThisCalling()
	{
	 this(10);
	 System.out.println("constructor 3");
	}
	SuperAndThisCalling(int a)
	{
		super();
		System.out.println("constructor 4");
	}
	public static void main(String[] args) 
	{
		//WAP to use super and this calling statement within classes and between 
		//classes for constructors.
		new SuperAndThisCalling();
	}
}

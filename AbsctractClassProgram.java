package assignments;
abstract class Abc
{
	abstract void method1();
	
}
abstract class Xyz extends Abc
{
	abstract void method2();
}
public class AbsctractClassProgram extends Xyz
{

	public static void main(String[] args) 
	{
     
	AbsctractClassProgram a = new AbsctractClassProgram();
	 a.method1();
     a.method2();
	}

	void method2() 
	{
		System.out.println("method 2 logic");
	}
	void method1() 
	{
		
		System.out.println("method 1 logic");
	}

}

package assignments;
interface  A1
{
 void method1();
}
interface A2 extends A1
{
  void method2();
}
public class InterfaceProgram implements A1, A2
{

	public static void main(String[] args) 
	{
     
	InterfaceProgram a = new InterfaceProgram();
	 a.method1();
     a.method2();
	}

	public void method2() 
	{
		System.out.println("method 2 logic");
	}
	public void method1() 
	{
		
		System.out.println("method 1 logic");
	}
}

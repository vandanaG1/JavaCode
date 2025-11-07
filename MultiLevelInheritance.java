package assignments;
class A
{
	 void method1()
     {
             System.out.println("Method 1");
     }
}
class B extends A
{
	void method2()
    {
            System.out.println("Method 2");
    }
}
public class MultiLevelInheritance extends B
{
	void method3()
    {
            System.out.println("Method 3");
    }
	public static void main(String[] args) 
	{
		//WAP with multi level inhetitance		
		MultiLevelInheritance a1=new MultiLevelInheritance();
		a1.method1();
		a1.method2();
		a1.method3();
	}
}

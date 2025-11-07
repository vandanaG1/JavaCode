package assignments;
class ParentClass
{
	public ParentClass()
	{
		this("hi");
		System.out.println("public constructor");
		
	}
	
	protected ParentClass(int a)
	{
		
		System.out.println("protected constructor");

	}
	ParentClass(String s)
	{
		this(5);
		System.out.println("default constructor");

	}
	
}
public class ConstructorAccessSpecifier extends ParentClass
{
	
	ConstructorAccessSpecifier()
	{
		super(5);
		System.out.println("subclass constructor");
	}

	public static void main(String[] args) 
	{
		
		ConstructorAccessSpecifier c=new ConstructorAccessSpecifier();
		
	}

}

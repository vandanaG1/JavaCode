package assignments;
class X
{
    void method() 
    {
    	    	System.out.println("method of class X");
    }
}
class Y extends X
{
    void method() 
    {
    	super.method();
    	System.out.println("method of class Y");
    }
}
class Z extends Y
{
    void method() 
    {
    	super.method();    
    	System.out.println("method of class Z");
    }
}
public class MthodOverride extends Z
{
	void method()
    {
            super.method();
            System.out.println("method of class MthodOverride");
    }
	public static void main(String[] args) 
	{
		// WAP for method overriding with 4 classes
		MthodOverride a1=new MthodOverride();
		a1.method();
		        
		             


	}

}

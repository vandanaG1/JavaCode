package assignments;

public class StringBuffer43 
{

	public static void main(String[] args) 
	{

    StringBuffer s1 = new StringBuffer("Vandana ");
    s1.append(" Godugu");
    s1.insert(8, 'V');
    System.out.println(s1);
    s1.replace(10, 16, "GODUGU");
    System.out.println(s1);
    StringBuffer s2 = new StringBuffer("abcdef");
    System.out.println(s2.substring(4));
    System.out.println(s2.reverse());
    s2.delete(4, 6);
    System.out.println(s2);
    
	}

}

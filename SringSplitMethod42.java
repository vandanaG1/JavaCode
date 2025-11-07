package assignments;

import java.util.Arrays;

public class SringSplitMethod42 
{

	public static void main(String[] args) 
	{
		String s = "Monday Tuesday Wednesday";
		System.out.println("String before Split ->"+s);
		String[] s1= s.split(" ");
		System.out.println("String after Split");
       for(int i =0;i<s1.length;i++)
       {
    	   System.out.println(s1[i]);
       }
        System.out.println("String after Split as Array ->"+Arrays.toString(s1));
        
        String s3 = "Hello|World";
        System.out.println("String before Split ->"+s3);
        String[] s4= s3.split("\\|", 2);
        System.out.println("String after Split");
        for(int i =0;i<s4.length;i++)
        {
     	   System.out.println(s4[i]);
        }
	}

}

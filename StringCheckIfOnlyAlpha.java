package assignments;

import java.util.Arrays;

public class StringCheckIfOnlyAlpha 
{
	static int countofAlpha=0;
    
	public static void main(String[] args) 
	{
		  
	      
	                String input="vandana";
	                char [] c1=input.toCharArray();
	                System.out.println(Arrays.toString(c1));
	                for(int i=0;i<c1.length;i++)
	                {
	                boolean b1=Character.isAlphabetic(c1[i]);
	              

	                        if(b1)
	                        {
	                                countofAlpha++;
	                        }
	                       
	                }
	                System.out.println("Number of ALphabets in the Given String is -> "+countofAlpha);         
	                if(countofAlpha==input.length())
	                {
	                	System.out.println("The String -> "+input+", contains only alphabets");
	                }
	               
	                
	                StringBuffer s2= new StringBuffer("hello");
	                System.out.println(s2.capacity());
	                System.out.println(s2.length());
	               
	                
	}

}

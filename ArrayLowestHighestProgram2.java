package assignments;
import java.util.Arrays;
import java.util.Scanner;

	  
public class ArrayLowestHighestProgram2 
{

	public static void main(String[] args) 
	{
		Scanner s1= new Scanner(System.in);
		  System.out.println("enter the size of array");
		  int[] input= new int[s1.nextInt()];
		  for(int i=0;i<input.length;i++)
		  {
			  System.out.println("enter the value of array at the position -> "+i);
			  input[i]=s1.nextInt();
		  }
		  System.out.println("The array of numbers");
		  System.out.println(Arrays.toString(input));
		  int max = input[0];
		  int min = input[0];
		  for(int i =0; i<input.length;i++)
		  {
		    if(input[i]>max)
		    {
		    	 max=input[i];
		    }
		    
		    if(input[i]<min)
		    {
		    	 max=input[i];
		    }
		  }
		  System.out.println("The lowest number is -> "+ min);
		  System.out.println("The Highest number is -> "+ max);
		  s1.close();
	    }
	}

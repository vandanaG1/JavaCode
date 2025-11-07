package assignments;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayAtRunTime 
{

	public static void main(String[] args) 
	{

     Scanner s1=new Scanner(System.in);
     System.out.println("enter the array size");
     int[] input = new int[s1.nextInt()];
     for(int i=0;i<input.length; i++)
     {
    	 System.out.println("enter the value at->"+i);
    	 input[i]=s1.nextInt(); 
     }
     System.out.println(Arrays.toString(input));
     s1.close();
     
	}

}

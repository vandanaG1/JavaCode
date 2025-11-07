package assignments;

import java.util.Arrays;

public class ArrayProgram40 
{

	public static void main(String[] args) 
	{
     int[] number = new int[6];
     number[0]=10;
     number[1]=46;
     number[2]=100;
     number[3]=35;
     number[4]=98;
     number[5]=35;
     int numberPresent = 35;
     int count =0;
     System.out.println(Arrays.toString(number));
     for(int i =0;i<number.length;i++)
     {
    	 
    	 if(number[i]==numberPresent)
    	 {
    		 System.out.println("The number "+ number[i]+" is present in the Array at the position->"+i);
    		 count++;
    	 }
    	 
     }
    
     System.out.println("The number is present "+count +" times");
	}

}

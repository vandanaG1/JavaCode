package assignments;

import java.util.Scanner;

public class Circumference 
{
    
	public static void main(String[] args) 
	{
		// WAP to find area and circumference of a circle, triangle , 
		//rectangle , square using scanner class
		
		 Scanner s1=new Scanner(System.in);
         System.out.println("The radius of circle is->");
         double radius= s1.nextDouble();
         double circum=2*Math.PI* radius;
         System.out.println("The circumference of circle is->");
         System.out.println(circum);
         
         System.out.println("The side1 of triangle is->");
         int side1= s1.nextInt();
         System.out.println("The side2 of triangle is->");
         int side2= s1.nextInt();
         System.out.println("The side3 of triangle is->");
         int side3= s1.nextInt();
         int circum1=side1+side2+side3;
         System.out.println("The circumference of triangle is->");
         System.out.println(circum1);
         
         System.out.println("The length of Rectangle is->");
         int length= s1.nextInt();
         System.out.println("The width of Rectangle is->");
         int width= s1.nextInt();
         int circum2=2*(length*width);
         System.out.println("The circumference of Rectangle is->");
         System.out.println(circum2);
         
         System.out.println("The side of square is->");
         int side= s1.nextInt();
         int circum3=4*side;
         System.out.println("The circumference of square is->");
         System.out.println(circum3);
         s1.close();
         
	}

}

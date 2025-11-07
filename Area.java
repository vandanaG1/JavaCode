package assignments;

import java.util.Scanner;

public class Area 
{

	public static void main(String[] args) 
	{
		// WAP to find area and circumference of a circle, triangle , 
				//rectangle , square using scanner class
				
				 Scanner s1=new Scanner(System.in);
		         System.out.println("The radius of circle is->");
		         double radius= s1.nextDouble();
		         double area=Math.PI* radius*radius;
		         System.out.println("The area of circle is->");
		         System.out.println(area);
		         
		         System.out.println("The height of triangle is->");
		         int height= s1.nextInt();
		         System.out.println("The base of triangle is->");
		         int base= s1.nextInt();
		         double area1=0.5* height*base;
		         System.out.println("The area of triangle is->");
		         System.out.println(area1);
		         
		         System.out.println("The length of Rectangle is->");
		         int length= s1.nextInt();
		         System.out.println("The width of Rectangle is->");
		         int width= s1.nextInt();
		         int area2=length*width;
		         System.out.println("The area of Rectangle is->");
		         System.out.println(area2);
		         
		         System.out.println("The side of square is->");
		         int side= s1.nextInt();
		         int area3=side*side;
		         System.out.println("The area of square is->");
		         System.out.println(area3);
		         s1.close();

	}

}

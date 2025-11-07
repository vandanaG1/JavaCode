package assignments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorNListIterator44 
{

	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>(); 
		a1.add(785); 
		a1.add(674); 
		a1.add(854); 
		a1.add(865); 
		a1.add(898); 
		System.out.println("Collection a1 ->"+a1); 
		System.out.println("Forward Iteration using  Iterator"); 
		Iterator<Integer> i1= a1.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
        
		System.out.println("Forward Iteration using ListIterator"); 
		ListIterator<Integer> i2 = a1.listIterator();
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		
		System.out.println("Backword Iteration using ListIterator"); 
		
		while(i2.hasPrevious())
		{
			System.out.println(i2.previous());
		}
	}

}

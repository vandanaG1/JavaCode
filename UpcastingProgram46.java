package assignments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UpcastingProgram46 
{

	public static void main(String[] args) 
	{
		List<Integer> l1 = new ArrayList<Integer>();
		l1.add(10);
		l1.add(20);
		l1.add(20);
		l1.add(10);
		l1.add(50);
		l1.add(60);
		System.out.println(l1.toString());
		Object[] a= l1.toArray();
		for(int i =0; i<a.length-1;i++)
			{
			System.out.println(a[i]);
			}
		System.out.println("printing l1");
		for(Integer i1:l1)
		{
			System.out.println(i1);
		}
		List<Integer> l2 = new ArrayList<Integer>();
		l2.add(100);
		l2.add(65);
		l2.add(40);
		l2.add(98);
		l2.add(45);
		l2.add(60);
		l2.addAll(0, l1);
		Iterator<Integer> i = l2.iterator();
		System.out.println("iterator");
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		
		System.out.println("Collection l1 ->"+l1);
		System.out.println("Collection l2 ->"+l2);
		
		System.out.println("Removed first element from Collection l2 ->"+l2.removeFirst());
		System.out.println("Collection l2 ->"+l2);
		System.out.println("The Object 40 is present at the index of ->"+l2.indexOf(40));
		

	}

}

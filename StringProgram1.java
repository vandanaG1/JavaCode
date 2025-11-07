package assignments;

import java.util.Arrays;

public class StringProgram1 
{
  public static void main(String[] args) 
  {
  String s="hello";
  char[] c = s.toCharArray();
  for(int i = 0; i<s.length();i++)
  {
	  System.out.println(c[i]);
  }
  System.out.println(Arrays.toString(c));
  
  char[] c1= new char[3];
  c1[0]='a';
  c1[1]='b';
  c1[2]='c';
  for(int i = 0; i<c1.length;i++)
  {
	  System.out.println(c1[i]);
  }
  System.out.println(Arrays.toString(c1));
  Arrays.equals(c, c1);
  StringBuffer sb = new StringBuffer("hello");
  System.out.println(sb.capacity());
  sb.ensureCapacity(30);
  System.out.println(sb.capacity());
  
  
  }
}

package Introduction;

import java.util.ArrayList;

public class StringsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//String is an object.  Can be created in 2 ways literal and using New
		
		//String Literals. Both s1 and s2 will share same memory as their values are same.
		String s1="a";
		String s2="a";
		
		//String Object. s3 and 4 have different memories.
		String s3 = new String("A");
		String s4 = new String("A");
		
		
	//Splitting a String	
		String s= "Rahul Shetty Academy";
		String[] splittedString = s.split(" ");
		
		for(String a:splittedString)
		{
			System.out.println(a);
		}
		
		
		//Printing a character in a string
System.out.println("Second Character "+s.charAt(1));
	}

}

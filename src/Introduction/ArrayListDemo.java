package Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> a = new ArrayList<String>();
		
		a.add("A");
		a.add("B");
		a.add("C");
		
		System.out.println("Second Value is "+a.get(1));
		System.out.println("Size of ArrayList is "+a.size());
		
		for (String i:a)
		{
			System.out.println(i);
		}
		
		
		// Check if array list has a item
		System.out.println(a.contains("A"));
		
		
		//Converting Array to Array List
		String[] arr2 = { "A", "B", "C" };
		List<String> l = Arrays.asList(arr2);		
	}

}

package Introduction;

public class ArraysDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr1 = new int[5];

		arr1[0] = 0;
		arr1[1] = 1;
		arr1[2] = 1;
		arr1[3] = 3;
		arr1[4] = 4;

		String[] arr2 = { "A", "B", "C" };

		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i]);
		}
		
		
		for(String i:arr2)
		{System.out.print(i);}
		
	}
}


















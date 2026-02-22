package Introduction;

import java.util.ArrayList;

public class ExcelTest {

	 public static void main(String[] args) throws Exception {
ExcelFunctionality e= new ExcelFunctionality();	
ArrayList<String> al =e.getData("Add Profile");

al.forEach(s-> System.out.println(s));
	 }
	
}

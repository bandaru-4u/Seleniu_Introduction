package Introduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;

public class Streams_Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> names = new ArrayList<String>(); 
		
		names.add("Akhil");
		names.add("Andrew");
		names.add("Bell");
		names.add("cash");
		
		String[] ss= {"Hi","Joe","Bye"};
		List<String> names1= Arrays.asList(ss);
		//Print no of records starting with 'A'
		long countOfRecords =names.stream().filter(s->s.contains("A")).count();
		System.out.println(countOfRecords);
		long l=	Stream.of("BBB","CCCC","DDDDDD").filter(s->
		{
			s.contains("B");
			return true;
		}).count();
		
		//Print all values whose length is > 4
		names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		
		//Print first value whose length is > 4 
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));

		
		//print all values in upper case whose length is > 4
		names.stream().filter(s->s.length()>4).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		
		//print names which have first letter as 'A' with uppercase in sorted
	names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	
		
		//Merging 2 streams
	Stream<String> newStream=Stream.concat(names.stream(), names1.stream());
	newStream.sorted().forEach(s->System.out.println(s));
	
	//Look if a stream contains value 'Hi'for assertions
	Stream<String> newStream1=Stream.concat(names.stream(), names1.stream());
     boolean expected=newStream1.anyMatch(s->s.equalsIgnoreCase("Hi"));
     System.out.println(expected);
     Assert.assertTrue(expected);

 	//Using Collect Method to convert Stream to List
List<String> ls=Stream.of("AB","BA","AC","DA").filter(s->s.startsWith("A")).map(s->s.toLowerCase())
	.collect(Collectors.toList());
	}
	

}
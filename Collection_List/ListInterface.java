package Collection_List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list1 = new ArrayList<>();
		
		list1.add("C");
		list1.add("Java");
		list1.add("Python");
		
		System.out.println("list values are"+list1);
		
		// using for each loop
		
		for(String a: list1) {
			System.out.println(a);
		}
		
		// Retrieve element using get() method
		
		System.out.println("Retrieve element using get()"+ list1.get(2)+" using getFirst() method "+list1.getFirst());
		
		// Maintains Ascending order
		Collections.sort(list1); 
		System.out.println("Ascending order"+list1);
		
//		Reverse a string		
		Collections.reverse(list1);
		System.out.println("After reversal"+list1);
	}

}

package Collection_Map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

/*
 	Given a studentNameMarksMap having name of students as keys and their marks in 
 	mathematics as values, give required grace marks and pass those students who have scored 
 	above 30. Passing marks is 35?
  */
public class Hashmap_replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		HashMap<String, Integer> stdhashmap = new HashMap<String, Integer>();
		
		System.out.println("Enter N:");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter student Name: ");
			String name = sc.nextLine();
			System.out.println("Enter Maths Marks: ");
			int maths_mark = sc.nextInt();
			sc.nextLine();
			
			stdhashmap.put(name, maths_mark);
		}
		
		System.out.println("Display the students Marks ");
		stdhashmap.forEach( (key, value) -> System.out.println(key+" : "+value));
		
		System.out.println("After giving the grace marks");
		
		stdhashmap.replaceAll((key, value) -> {
			if(value<35 && value>=30) {
				value = value + (35-value);
			}
			return value;
		});
		
		stdhashmap.forEach((key, value) -> System.out.println(key+" : "+ value));
		
	}
}

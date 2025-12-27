package Collection_Map;

import java.util.HashMap;
import java.util.Scanner;

public class HashMap_Check_given_key_exists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<Integer, String> stdhashmap = new HashMap<Integer, String>();
		Scanner sc = new Scanner(System.in);
		
		// ENter the number of students
		System.out.println("ENter the number of students: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter Student ID: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter Student Name: ");
			String name = sc.nextLine();
			
			stdhashmap.put(id, name);
		}
		//Print the hashmap
		System.out.println("Student details using hashmap");
		stdhashmap.forEach((key, value) -> System.out.println(key +" : "+value));

		
//		Check the given Student is exists or not.
		
		System.out.println("Enter Student to search: ");
		int sid = sc.nextInt();
		
		if(stdhashmap.containsKey(sid)) {
			System.out.println("Student Name: "+stdhashmap.get(sid)+ " is present");
		}
		else{
			System.out.println("Student Name: "+stdhashmap.get(sid)+ " is Not present");
		}
		
		sc.close();
	}

}

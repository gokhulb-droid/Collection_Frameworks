package Collection_Map;

import java.util.HashMap;
import java.util.Scanner;

public class Hashmap_update_existing_values {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		HashMap<Integer, String> stdhash = new HashMap<Integer, String>();
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter student id; ");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter student Name: ");
			String name = sc.nextLine();
			
			stdhash.put(id, name);
		}
		
		System.out.println("Enter student id to update the value: ");
		int update_id = sc.nextInt();
		sc.nextLine();
		
		if(stdhash.containsKey(update_id)) {
			System.out.println("Enter updated value: ");
			String update_name = sc.nextLine();
			
			stdhash.replace(update_id, update_name);
			
			System.out.println("After updation");
			
			System.out.println(stdhash);
		}
		else {
			System.out.println("Student id:"+update_id+" not found");
		}

	}

}

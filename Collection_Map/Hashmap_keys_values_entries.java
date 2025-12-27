package Collection_Map;

import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.stream.Collectors;

/*
 * keyset() - Return list/set of keys
 * values() - Return list/set of values
 * entryset() - Return list/set of all entries
*/

public class Hashmap_keys_values_entries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		HashMap<Integer, String> stdhashmap = new HashMap<Integer, String>();
		
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter student id: ");
			int sid = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter Student name: ");
			String name = sc.nextLine();
			
			stdhashmap.put(sid, name);
		}
		
		// get the List of keys 
		List<Integer> keylist = stdhashmap.keySet().stream().collect(Collectors.toList());
		System.out.println("List of student id: "+keylist);
		
		// get the list of values
		List<String> keyValues = stdhashmap.values().stream().collect(Collectors.toList());
		System.out.println("List of Student Names: "+keyValues);
		
		// Show all the entire entries
		List<Entry<Integer, String>> entries = stdhashmap.entrySet().stream().collect(Collectors.toList());
		System.out.println("Entries: "+entries);
	}

}

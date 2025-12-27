package Collection_Map;

import java.util.HashMap;

public class HashMap_find_list_values_Frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] inputArray = {4, 7, 2, 9, 1, 7, 1, 4, 7, 8};
		
		HashMap<Integer, Integer> frequency = new HashMap<Integer, Integer>();
		
		for(int i: inputArray) {
			frequency.put(i, frequency.getOrDefault(i, 0) + 1);
		}
		
		frequency.forEach((key, value) -> System.out.println(key+" : "+value));
		
		System.out.println("=================================");
		System.out.println("Character frequency counts..");
		String inputStr = "Java Spring boot Developer";
		
		HashMap<Character, Integer> charfreq = new HashMap<Character, Integer>();
		
		for(char c: inputStr.toCharArray()) {
			charfreq.put(c, charfreq.getOrDefault(c, 0) + 1);
		}
		
		charfreq.forEach((key, value) -> System.out.println(key+" : "+value));
	}

}

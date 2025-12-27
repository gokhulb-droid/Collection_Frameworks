package Collection_Map;

import java.time.LocalDate;
import java.util.HashMap;

/*
 Given medicinesExpDateMap having name of medicines as keys and their expiry date as values,
 how do you remove all the medicines from medicinesExpDateMap if they have gone past their expiry date?
 */

/*
 To solve such problems where you have to remove some entries of a HashMap based on some condition, 
 we chain together two methods – entrySet() and removeIf() – as follows.
 */

public class Hashmap_entryset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 //Creating an empty medicinesExpDateMap
        
        HashMap<String, LocalDate> medicinesExpDateMap = new HashMap<String, LocalDate>();
         
        //Inserting medicines with their exp date as values into medicinesExpDateMap
         
        medicinesExpDateMap.put("Amoxicillin Tabs", LocalDate.of(2024, 8, 27));
        medicinesExpDateMap.put("Paracetamol Tabs", LocalDate.of(2025, 1, 23));
        medicinesExpDateMap.put("Vitamin D Capsules", LocalDate.of(2026, 12, 06));
        medicinesExpDateMap.put("Accelofenac Tabs", LocalDate.of(2025, 6, 10));
        medicinesExpDateMap.put("Azithromycin Tabs", LocalDate.of(2027, 1, 30));
        medicinesExpDateMap.put("Citirizine Tabs", LocalDate.of(2023, 9, 21));
        medicinesExpDateMap.put("Folic Acid Tabs", LocalDate.of(2028, 11, 17));
         
        System.out.println("==================");
        System.out.println("Before Remove");
        System.out.println("==================");
        
        medicinesExpDateMap.forEach((key,value) -> System.out.println(key+" : "+value));

        System.out.println("==================");
        System.out.println("After checked Expiry Date");
        System.out.println("==================");
        
        medicinesExpDateMap.entrySet().removeIf( entry -> entry.getValue().isBefore(LocalDate.now()) );
        
        medicinesExpDateMap.forEach((key, value) -> System.out.println(key+" : "+value));
        
        
        
	}

}

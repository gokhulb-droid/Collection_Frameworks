package Collection_Map;

import java.util.HashMap;

public class Creation_HashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		What are the ways to create a HashMap in Java
		
//		1. creating an HashMap with default initial capacity and load factor
		HashMap<String, Integer> map1 = new HashMap<String, Integer>();
		
	    //2. Creating an empty HashMap with default load factor and 30 as initial capacity
        
        HashMap<String, Integer> map2 = new HashMap<String, Integer>(30);
          
        //3. Creating an empty HashMap with 30 as initial capacity and 0.5 as load factor
          
        HashMap<String, Integer> map3 = new HashMap<String, Integer>(30, 0.5f);
          
        //4. Creating HashMap by copying all mappings from another Map
          
        HashMap<String, Integer> map4 = new HashMap<String, Integer>(map1);

	}

}

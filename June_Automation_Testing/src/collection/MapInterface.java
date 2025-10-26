package collection;

import java.util.HashMap;

public class MapInterface {

	public static void main(String[] args) {
		
		
	HashMap<Integer,String> map = new HashMap<Integer,String> ();
	
	map.put(1, "Pune");
	map.put(2, "mumbai");
	map.put(3,"Delhi");
	
	System.out.println(map.size());
//map.remove(2);
System.out.println(map);
System.out.println(map.get(3));

System.out.println(map.keySet());
System.out.println(map.values());
System.out.println(map.entrySet());

for( int k :map.keySet()) {
	System.out.println(map.get(k)); 
	
}



	}

}

package LogicalPrograms;

import java.util.Arrays;

public class anagram {
	
	// race
	//care
	//JAva
	//avaj
	
	public static void main(String[] args) {
		 String s1= "Aace";
		 String s2= "care";
		 String s3 = "java";
		 String s4= "avaj";
		 
		if(s1.length() == s2.length()) {
			 
		char[] c1 = s1.toCharArray();
	    char[] c2 = s2.toCharArray();
	    Arrays.sort(c1);
	    Arrays.sort(c2);
	    
			boolean result = Arrays.equals(c1, c2);
			
			if(result)
				
			{
				
				System.out.println(s1 + " and " + s2 + " Are anagram string");
			}
			else {
				System.out.println(s1 + " and " + s2 + " Are not anagram string");
				
			}
		}
		
		
	}
	

}

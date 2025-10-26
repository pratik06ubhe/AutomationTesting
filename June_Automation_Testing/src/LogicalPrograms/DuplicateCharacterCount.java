package LogicalPrograms;

public class DuplicateCharacterCount {

	public static void main(String[] args) {
		String str= "Automation"; // utomation
		char[] ch = str.toCharArray(); // 0 A,1 u
	    int count=0;
	    
	    for(int i=0;i<str.length();i++) {
	    	for(int j=i+1; j<ch.length;j++) {
	    		
	    		if(ch[i]==ch[j]) {
	    			
	    			System.out.println("Duplicat charaters are : "+ ch[i]);
	    			count++;
	    			
	    		}
	    	}
	    	}
	    
		
		System.out.println("number of duplicate charaters are : "+ count );

	}

}

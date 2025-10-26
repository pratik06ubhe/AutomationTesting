package LogicalPrograms;

public class DuplicateWords {

	public static void main(String[] args) {
		// Java,paython,c#,testing,automation
		// Java,paython,c#,test,automation
		
		String s1 []= {"Java","Python","C#","Testing","Automation"};
		String s2[]= {"Java","Python","C#","test","Automation"};
		
		
		for(int i=0; i<s1.length; i++) {
			for(int j=0; j<s2.length;j++ ) {
			
				if(s1[i]==s2[j]) {
					
					System.out.println("Duplicate words are "+ s1[i]);
				}
			}
				
				
				
				
				
				
				
				
				
				
				
		}
		
		
		
		
		
	}

}

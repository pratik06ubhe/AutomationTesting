package LogicalPrograms;

public class CounyWhiteSpeces {

	public static void main(String[] args) {
		String str ="Au tom atio n";
		int count=0;
		
		for(int i=0;i<=str.length()-1;i++) {
			
			char temp =str.charAt(i);
			
			if (temp==' ') {
				count++;
			}
		}
		System.out.println("number of white spaces are "+count );

	}

}

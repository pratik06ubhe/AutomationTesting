package string;

public class StringBufferExamples {

	public static void main(String[] args) {
//		String a= "Pratik";
//		String b="Ubhe";
//		String S1 = a.concat(b);
//		System.out.println(S1);// String is immutable
		
		StringBuffer sb= new StringBuffer("Automation"); // Automation testing 
		System.out.println("Before "+sb);
//		StringBuffer sb1 = sb.reverse();
//		System.out.println("After "+sb1);
		sb.append("Testing");
		System.out.println("After");
		System.out.println(sb);
		
		
	}

}

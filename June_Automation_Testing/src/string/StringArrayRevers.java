package string;

public class StringArrayRevers {

	public static void main(String[] args) {
		String s="Welcome";
		String rev =" ";
		char a[]=s.toCharArray();
		for(int i=s.length()-1;i>=0;i--) {
			System.out.println(a[i]);
		}
		
	}

}

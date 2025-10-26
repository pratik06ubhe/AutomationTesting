package string;

public class ReverseString2 {

	public static void main(String[] args) {
	 String a= "india";
	 String rev= " ";
	 
	 System.out.println("Oringal String "+a);
	 
	 for(int i=a.length()-1;i>=0;i--) {
		 
		 rev=rev+a.charAt(i);
	 }
	 System.out.println("Reverse String "+ rev);
	 
	 
	}

}

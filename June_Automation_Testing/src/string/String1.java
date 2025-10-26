package string;

public class String1 {

	public static void main(String[] args) {
		String S1="Automation";// auto
		System.out.println(S1);
		String S2= new String("Testing");
		String S3 = "With JAVA";
		
		//System.out.println(S1);
		
		System.out.println(S1==S2); //
		System.out.println(S1.equals(S2));
		S1.length();
		System.out.println(S1.length());
		
		System.out.println(S1+" "+ S2);
	System.out.println(S1.concat(S2).concat(S3));
		System.out.println(S1.concat(S2+S3));
		
		String S4= "   India   ";
		
		 System.out.println("Before "+S4.length());
		 
		 System.out.println("After "+S4.trim().length());
		 
		 System.out.println(S1.charAt(2));
		 
		 System.out.println(S1.contains("Auto"));
		 System.out.println(S2.contains("st"));
		 System.out.println(S1.replace('A', 'a'));
		 
		  String S5= "India is my country";
		  System.out.println(S5.replace("my", "Our"));
		  System.out.println(S1.substring(0,3));
		  
		  String S6 ="JAVA ISLANG";// JAVA IS LAN // SPLIT 4
		  System.out.println(S6.toLowerCase());
//		  System.out.println(S6.substring(0,3).substring(4,5).substring(6,8));
//		  System.out.println(S6.split());
       System.out.println(S4.toUpperCase());
       String s= new String();
  	 s="pratik@ubhe";
  	 String[] M = s.split("@");
  	 System.out.println(M[0]);
  	 System.out.println(M[1]);
  	 
  	 
  	 String a1="abc@xyz";
         String[]b = a1.split("@");    //abc 1 ,xyz 2 {"abc","xyz"}

  	 System.out.println(b[0]);
  	 System.out.println(b[1]);
  	 
  	 
  	 
  	 
  	 
  	 
}}
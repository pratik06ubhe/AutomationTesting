package wrapper;

public class Test1 {

	public static void main(String[] args) {
		 String s = "ATGB&*((^2345566vnjf"; // int,double,float,long,short,byte
//		 String a ="5885";
//		 String p = s+a;
		 //System.out.println(p);
		 //1. String > int Interger.parsInt(String Value);
		 // 2. String > Double.parsDouble(String value); //Long,short,Byte,Float
		 // 3. String > Boolean.parsBoolean(String value);
     	//	 4. String > Not possible
		 
		
		 
		 String S1 = "10";
		 String S2= "20";
		
		  System.out.println("Addition of two num: "+(Integer.parseInt(S1)+Integer.parseInt(S2)));
		  String S3= "23.23";
		  String S4="12.12";
		  
		 System.out.println("Addtion of double: " +(Double.parseDouble(S3)+Double.parseDouble(S4)));

	}

}

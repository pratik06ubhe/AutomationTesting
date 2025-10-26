package array;

public class Array2 {
public static void main(String[] args) {
	
	String str[] = new String [5];
	
	str[0]= "Pune";
	str[1]="Mumbai";
	str[2]="Nashik";
	str[3]="Nagpur";
	str[4]="Latur";
//	str[5]="Kolhapur";
	 System.out.println(str[2]);
	 
	 System.out.println("===============================Using For loop===============================");
	for(int Test=0; Test<=str.length-1;Test++) {
		
		System.out.println(str[Test]);
	}
	System.out.println("===============================Using For Each loop===============================");
	
	for(String x:str) {
		System.out.println(x);
	}
}
}

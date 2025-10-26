package array;

public class Array4 {

	public static void main(String[] args) {

		// Array4 abc= new Array4();
		Object obj[] = new Object[5];
		obj[0] = 90;
		obj[1] = "Pune";
		obj[2] = '@';
		obj[3] = 12.5f;
		obj[4] = 12.33d;
		
		System.out.println(obj[0]);
		System.out.println("===============================Using For loop===============================");
		
		
for(int demo=0; demo<=obj.length-1;demo++) {
	
	System.out.println(obj[demo]);
}
System.out.println("===============================Using For Each loop===============================");
for(Object d:obj) {
	System.out.println(d);
	
}
	}

	
	
	
}

package variableAndDataType;

public class nonStaticMethods {
	
	public static void main(String[] args) {
		
		//non static regular method calling from same class
		//object creation
		// syntax : className refrenceVariableName=new className;
		nonStaticMethods obj1=new nonStaticMethods();
		obj1.mumbai();// calling method from same class;
		obj1.pune();
		
		differentclass2 obj2=new differentclass2(); // calling method from different class
		obj2.india();
		
	}
	public void mumbai() {
		//int a=10;
		
		 System.out.println("Mumbai is economic capital");}
	 public void pune() {
		// int s=20;
		 System.out.println("Pune is traditional capital");
	 }
 
}

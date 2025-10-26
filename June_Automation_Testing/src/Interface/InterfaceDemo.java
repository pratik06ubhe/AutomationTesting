package Interface;

interface shape {
	
	int a = 10; // static & final
	int b = 20; // static & final
	
	default void circle() {
		System.out.println("Circle is default method"); // default
	}
	 static void rectangle() {
		 System.out.println("Rectangle is static method");  // static 
	 }
	 
	 void tringle(); // abstract 
	 
	 
}
public class InterfaceDemo implements shape  {
	
	public static void main(String[] args) {
		InterfaceDemo b = new InterfaceDemo();
		b.circle();
		b.tringle();
	shape.rectangle();
	
	System.out.println(shape.a);
	System.out.println(shape.b);
	System.out.println("Multiplication " + shape.a * shape.b);

		
	}

	@Override
	public void tringle() {
	System.out.println("This is abstract method");
		
	}
	
	
	
}

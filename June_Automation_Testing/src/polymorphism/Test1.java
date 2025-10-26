package polymorphism;

public class Test1 {


	public void addition () {
		System.out.println("Hello");
	}
	public void addition(int a) {
		System.out.println(a);
		
	}
	public void addition(int x, int y) {
		
		System.out.println(x+y);
	}
   public void addition(double x, int y) {
	   System.out.println(x+y);
	 
	 
 }
   public void addition(int y, double x) {
	   System.out.println(y+x);
		 
		 
   }
   
   public void addition(int x, double y ,float z) {
	   System.out.println(x+y+z);
   }
}

// 1. Method name should be common
// 2. Method should be parameterised
//3. we can add number of variables  but not same
// 4. sequnce must be different when we are using same data type
package OverRidding;

public class Test2 extends Test1 {
	 
	@Override
	public void rainbow() {
		super.rainbow();
		//System.out.println(super.a); // super is key word
		System.out.println("Red");
		System.out.println("Yellow");
		
		
	}
	 public static void main(String[] args) {
		Test2 obj = new Test2();
		obj.rainbow();
	}

}

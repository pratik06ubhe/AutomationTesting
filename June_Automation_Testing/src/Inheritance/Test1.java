package Inheritance;

public class Test1 {
	
	// Aquiring all properties(variable) and behaviour(methods) from the one class to another class
	// types - 1. single 2. multi level 3.hiearchy 4.multiple level
	
	//ketyword - extends
	
//	  B obj = t.new B();
//	System.out.println(obj.a);
//	   System.out.println("Accessing variable a: " + obj.a);
//       obj.display();               // Inherited method
//       System.out.println("Accessing variable b: " + obj.b);
//       obj.show();  
	
	
	
	
	class A {
		
		int a =10;
		void display() {
		System.out.println(a);
		}
	}
	
	class B extends A {
		
		int b =100;
		void show() {
			System.out.println(b);
		}
	}
	
		
	public static void main(String[] args) {
		Test1 t = new Test1();

		B b= t.new B();
//	System.out.println(b.a);
//	System.out.println(b.b);
		b.display();
		b.show();
		
		
		
		
		
	}

}

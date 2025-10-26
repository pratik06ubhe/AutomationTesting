package variableAndDataType;

public class Test2 {
   int a =1000; // non static global variable 
   int c= 3000; 
   int cv=890;
   int ss=90;
  static int  b=100; //static global variable
  
  
	public static void main(String[] args) { // MAIN METHOD : to inititialise the the code , or to execute the code 
//		Test2 nw = new Test2();
//		int b=nw.a+10;
//		System.out.println(b);
		 Test2 module= new Test2();
		int c= module.a+1000;
		
		int mn=module.cv-78900;
		System.out.println(mn);
				
				
				
	System.out.println(c);
	System.out.println(module.c);
	int a = 10+b; //local variabl
	System.out.println(a);
	pune1();
	pune2();
	int m=19+b;
	System.out.println("Value of M"+" "+m);
	
	
	}
 public static void pune1() { //STATIC METHOD
	 //int a= 10+20;
	 System.out.println("METHOD 1");
 }
 public static void pune2() {//STATIC METHOD
	 System.out.println("METHOD 2");
	 
 }
}

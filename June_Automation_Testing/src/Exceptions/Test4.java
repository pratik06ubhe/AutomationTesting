package Exceptions;

public class Test4 {

	public static void main(String[] args) {
		// Multiple catch blocks
		
		
		System.out.println("Program Start");
		String s1=null;
		try {
			System.out.println(s1.length());
		}
		catch(NullPointerException e) {
			System.out.println("Handle Exception 1");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			System.out.println("Handle exception 2");
		}
		catch(NumberFormatException e) {
			System.out.println(e.getMessage());
			System.out.println("Handle exception 3");
		}
		finally {
			System.out.println("finally block");
		}
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	System.out.println("Hello world");
	}

}

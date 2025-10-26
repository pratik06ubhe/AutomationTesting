package Exceptions;

import java.util.Scanner;

public class Test3 {
	public static void main(String[] args) {
		/**
		 * try{
		 * statement 
		 * 
		 * }
		 * Catch(exception name)
		 * {
		 * 
		 *  syso(Invalid input string);
		 * }
		 */
		 System.out.println("Program Started");
		 
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		int num =sc.nextInt();
		try {
		System.out.println(100/num);
		}
		catch(ArithmeticException e)  {
			
			System.out.println("At line no. 24, Invalid Input, Please enter vaild number");
			System.out.println("Hello");
		}
	  
		String S1="123456";
		String S2="India";
		try {
			
			int num1= Integer.parseInt(S2);
			System.out.println(num1);
		}
		
		catch(NumberFormatException e) {
			
			System.out.println("Exception occured");
			System.out.println("Hello world");
		}
		
		
		
	}

}

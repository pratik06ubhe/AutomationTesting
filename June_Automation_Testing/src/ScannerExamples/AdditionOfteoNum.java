package ScannerExamples;

import java.util.Scanner;

public class AdditionOfteoNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter First number");
		int num1 = sc.nextInt();
		System.out.println("Enter Second number");
		int num2 = sc.nextInt();
		System.out.println("Addition of two number "+(num1+num2));
	}

}

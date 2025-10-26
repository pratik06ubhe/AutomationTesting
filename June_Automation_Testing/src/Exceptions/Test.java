package Exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Test {
	 public static void divide(int a, int b) throws ArithmeticException {
	        if (b == 0) {
	            throw new ArithmeticException("Cannot divide by zero");
	        } else {
	            System.out.println("Result: " + (a / b));
	        }
	    }

	    public static void main(String[] args) {
	        try {
	            divide(10, 0); // This will cause an exception
	        } catch (ArithmeticException e) {
	            System.out.println("Exception caught: " + e.getMessage());
	        }
	    }
    }
	

}

package array;

import java.util.Arrays;

public class ArraySorting {

	public static void main(String[] args) {
		int a[]= {100,800,200,700,300,500,400,600}; //100,200,300,400......
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("After Sorting");
		System.out.println(Arrays.toString(a));
		
		
		

	}

}

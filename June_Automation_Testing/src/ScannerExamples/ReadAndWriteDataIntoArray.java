package ScannerExamples;

import java.util.Arrays;
import java.util.Scanner;

public class ReadAndWriteDataIntoArray {

	public static void main(String[] args) {
		int a[] = new int[5];// 0,1,2,3,4
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<a.length;i++) {
			System.out.println("enter value of the position "+i+":");
			a[i]= sc.nextInt();
			}


		System.out.println(Arrays.toString(a));

	}

}

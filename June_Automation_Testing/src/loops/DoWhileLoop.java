package loops;

public class DoWhileLoop {

	public static void main(String[] args) {
		int num = 1000;

		do {
			System.out.println(num); // 1 2 3 4 5
			num++; // 2 3 4 6
		}
		while (num <= 10); // false true true true false

		System.out.println("Program completed");


	}

}

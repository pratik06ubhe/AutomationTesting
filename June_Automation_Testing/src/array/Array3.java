package array;

public class Array3 {

	public static void main(String[] args) {
		 String a[]= {"Goa", "Delhi", "Maharashtra", "Gujrat","Punjab"};
		  System.out.println("===============For Loop===============");
		  for(int Test=0;Test<=a.length-1;Test++) {
			  System.out.println(a[Test]);
		  }
		  System.out.println("===============For Each Loop===============");
		  for(String z:a) {
			  System.out.println(z);
		  }
		 
	}

}

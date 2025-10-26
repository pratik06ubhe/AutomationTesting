package array;

public class Array1 {

	public static void main(String[] args) {
		int a[] = {1,8,3,4,5,6,9,23,9,10,20,12,13,78,908,5668,98754};//0,1,2,3,4,5,6
		
		//int a[]=new int[5];
//		a[0]= 1;
//		a[1]= 2;
//		a[2]= 3;
//		a[3]= 4;
//		a[4]= 5;
		// to find length of array 
		System.out.println("lenght of array "+a.length);
		//index value = n-1
		System.out.println("value of index 13th: "+a[13]);
//		
//		for(int i=0;i<=a.length-1;i++)	{
//			System.out.println(i);
//		}
//		
		for(int x:a) {
			
			System.out.println(x);
		}
		
	}

}

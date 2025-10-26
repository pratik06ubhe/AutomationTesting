package array;

public class ArrayDuplicatValueCount {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5,5,6,6,7,7,7,5};
	int num=7;
	int count=0;
	for(int x:arr) {
		if(x==num) {
			count++;
		}
		}
	System.out.println(count);
}
}

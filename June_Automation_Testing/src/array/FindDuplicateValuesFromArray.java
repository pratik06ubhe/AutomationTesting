package array;

public class FindDuplicateValuesFromArray {

	public static void main(String[] args) {
		int arr[]= {10,20,20,30,40,50,50,40,10,60};
		int len=arr.length;
		for(int i=0;i<len;i++) {
			
			for(int j=i+1;j<len;j++) {
				if(arr[i]==arr[j]) {
					System.out.println("Duplicate values "+arr[i]);
					
				}
				
			}
		}

	}

}

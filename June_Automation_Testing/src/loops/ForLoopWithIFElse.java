package loops;

public class ForLoopWithIFElse {

	public static void main(String[] args) {
		for(int i=0; i<=10;i++) {
			
			if(i%2==0) {
				System.out.println("Even Number: "+i);//0,2,4,6,8,10
			}
			else
			{
				System.out.println("Odd Number: "+i);//1,3,5,7,9
			}
		}
	}

}


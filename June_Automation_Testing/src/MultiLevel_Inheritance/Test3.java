package MultiLevel_Inheritance;

public class Test3 extends Test2 {

	
	public void son2() {
//		super.father();
		System.out.println("Own car");
		
		
	}
	public static void main(String[] args) {
		 Test3 obj= new Test3();
		 obj.son1();
		 obj.son2();
	}

}

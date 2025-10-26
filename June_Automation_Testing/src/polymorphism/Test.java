package polymorphism;

public class Test {

	public static void main(String[] args) {
		Test1 add = new Test1();
		
		add.addition();
		add.addition(10);
		add.addition(10,20);
		add.addition(10, 2.052);
		add.addition(2.0225,50);
		add.addition(2.25, 100);
		//add.addition(100, 2.25, 2.0);
		
	}

}

package abstraction;

public class Abstraction2 extends Abstraction1 {
	@Override
	public void M2() {

		System.out.println("Child class M2 method");
	}

	public void M4() {
		System.out.println("Child class M4 method");

	}
	public void M5() {
		System.out.println("Child class M4 method");

	} 
    public void M6() {
    	System.out.println("Heloo");
    }
    
    public static void main(String[] args) {
		
    	Abstraction1 obj = new Abstraction2();
	}

	@Override
	public void M3() {
		// TODO Auto-generated method stub
		
	}

}

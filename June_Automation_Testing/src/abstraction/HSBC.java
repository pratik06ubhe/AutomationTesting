package abstraction;

public class HSBC extends RBI {

	@Override
	public void creditcard() {
		System.out.println("HSBC Credit card");

	
	}

	@Override
	public void Debitacrd() {
		
		System.out.println("HSBC Debit card");

	}
	
	public static void main(String[] args) {
		
		RBI obj= new HSBC();
		  obj.creditcard();
		  obj.Debitacrd();
		  obj.Loan();
		  
		  
	}

}

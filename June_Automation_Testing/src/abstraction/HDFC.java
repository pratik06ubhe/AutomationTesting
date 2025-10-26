package abstraction;

public class HDFC extends RBI {

	@Override
	public void creditcard() {
		// TODO Auto-generated method stub
		System.out.println("HDFC CREDIT card");
	}

	@Override
	public void Debitacrd() {
		// TODO Auto-generated method stub
		System.out.println("HDFC Debit card");
	}

	public static void main(String[] args) {
		RBI obj= new HDFC();
		obj.Debitacrd();
		obj.creditcard();
		  obj.Loan();
		
	}
	

}

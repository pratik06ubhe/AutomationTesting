package Interface;

public class RBI implements USBank ,UKbank, IndianBank {
	 @Override
		public void CarLoan() {
			System.out.println("RBI Car Loan");
			}

		@Override
		public void eduLoan() {
			System.out.println("RBI edu Loan");
			
		}

		@Override
		public void HomeLoan() {
			System.out.println("RBI Home Loan");
			
		}

		@Override
		public void creditCard() {
			System.out.println("RBI Credit Card");
			
		}

		
	 
	public static void main(String[] args) {
		
		RBI b = new RBI();
		
		//b.BikeLoan();
		b.CarLoan();
	//	b.checkBalence();
		b.creditCard();
		//b.debitCard();
		b.eduLoan();
		b.HomeLoan();
		
	}
	

}

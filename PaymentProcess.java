package com.nit.methodOverloading;

public class PaymentProcess {

	public static void main(String[] args) {
		IO.println("Payment Menu");
		IO.println("Please select any one Payment Method from the Menu :");
		IO.println(" 1) Payment by using Cash");
		IO.println(" 2) Payment by using Credit Card");
		IO.println(" 3) Payment by using Debit Card");
		int ch=Integer.parseInt(IO.readln("Please enter your Payment choice [1/2/3]"));
		Payment p=new Payment();

		switch(ch) {
		case 1->{
			double amount=Double.parseDouble(IO.readln("Enter the amount you want to pay through cash :"));
			p.makePayment(amount);
		}
		case 2->{
			String cardHolderName=IO.readln("Enter your name : ");
			String creditCardNumber=IO.readln("Enter your 16 digit Credit Card Number : ");
			double amount=Double.parseDouble(IO.readln("Enter your Payment Amount : "));
			p.makePayment(cardHolderName, creditCardNumber, amount);
		}
		case 3->{
			String debitCardNumber=IO.readln("Enter debitCardNumber Number : ");
			double amount=Double.parseDouble(IO.readln("Enter your Payment Amount : "));
			p.makePayment(debitCardNumber, amount);

		}		
	}
}

}
class Payment{

	public void makePayment(double amount) {	
		if(!validateAmount(amount)) {
			System.err.println("  Error: Amount must be greater than zero.");
			System.exit(0);
		}
		
		IO.println("Processing payment via Cash...");
		IO.println("Amount Paid RS :"+amount);
		IO.println("Payment Successful!");
	}
	public void makePayment(String cardHolderName, String creditCardNumber,double amount) {
		if(!validateCardNumber(creditCardNumber)) {
			System.err.println("Error: Invalid card number. It must be 16 digits.");
			System.exit(0);
		}
		
		IO.println("Processing payment via Credit Card...");
		 IO.println("Card Holder: "+cardHolderName);
		 IO.println("Card Number: "+maskCardNumber(creditCardNumber));
		 IO.println(" Amount Paid RS : "+amount);
		 IO.println("Payment Successful!");
		
	}
	public void makePayment(String debitCardNumber, double amount) {
		
		if(!validateCardNumber(debitCardNumber)) {
			System.err.println("Error: Invalid card number. It must be 16 digits.");
			System.exit(0);
		}
		
		IO.println("Processing payment via Debit Card...");
		IO.println("Card Number: "+maskCardNumber(debitCardNumber));
		IO.println("Amount Paid RS :"+amount);
		IO.println("Payment Successful!");
	}
	
	private boolean  validateAmount(double amount)
	{
		if(amount<=0) {
			System.err.println("error");
			return false;
		}
		return true;
	}
	
	 private boolean validateCardNumber(String cardNumber) {
		 if(cardNumber.length()==16) {
			 return true;
		 }
		 return false;
	}
	 
	 private String maskCardNumber( String cardNumber) {
		 return cardNumber.substring(cardNumber.length()-4,cardNumber.length());
 
	 }
}

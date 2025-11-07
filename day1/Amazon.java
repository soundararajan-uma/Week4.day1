package week4.day1;

public class Amazon extends CanaraBank implements Payments {

//impementation of 4 unimplemented methods in interface
	@Override
	public void cashOnDelivery() {
		// TODO Auto-generated method stub
		System.out.println("the mode of payment is Cash on Delivery--->Interface Payments");
	}

	@Override
	public void upiPayments() {
		// TODO Auto-generated method stub
		System.out.println("the mode of payments is Upi Scanner--->Interface Payments");
	}

	@Override
	public void cardPayments() {
		// TODO Auto-generated method stub
		System.out.println("the mode of payment is CreditCard--->Interface Payments");
	}

	@Override
	public void internetBanking() {
		// TODO Auto-generated method stub
		System.out.println("The mode of payment is net banking--->Interface Payments");
	}
public static void main(String[] args) {
	Amazon az=new Amazon();
	//calling the method in abstract class CanaraBank 
	az.recordPaymentDetails();
	// calling the methods in Amazon
	az.cardPayments();
	az.cashOnDelivery();
	az.internetBanking();
	az.upiPayments();
}
}

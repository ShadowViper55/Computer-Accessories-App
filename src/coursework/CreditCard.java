package coursework;

public class CreditCard implements PaymentMethod{
	private int cardNumber;
	
	public CreditCard(int cardNumber) {
		// TODO Auto-generated constructor stub
		this.cardNumber = cardNumber;
	}
	
	@Override
	public Receipt processPayment(double amount, Address fullAddress) {
		// TODO Auto-generated method stub
		Receipt newReceipt = new Receipt(amount, fullAddress, Integer.toString(this.cardNumber), "Credit Card");
		return newReceipt;
	}

}

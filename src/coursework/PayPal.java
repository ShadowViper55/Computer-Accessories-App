package coursework;

public class PayPal implements PaymentMethod{
	private String email;
	
	public PayPal(String email) {
		// TODO Auto-generated constructor stub
		this.email = email;
	}

	@Override
	public Receipt processPayment(double amount, Address fullAddress) {
		// TODO Auto-generated method stub
		Receipt newReceipt = new Receipt(amount, fullAddress, this.email, "PayPal");
		return newReceipt;
	}

}

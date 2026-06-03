package coursework;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Receipt {
	private double amount; 
	private Address fullAddress;
	private String additional;
	private String paymentMethod;
	
	public Receipt(double amount, Address fullAddress, String additional, String paymentMethod) {
		// TODO Auto-generated constructor stub
		this.amount = amount;
		this.fullAddress = fullAddress;
		this.additional = additional;
		this.paymentMethod = paymentMethod;
		
	}
	
	public String toString() {
		// generates receipt as a string
		Date dateObj = new Date();
		SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy"); 
		String today = dateFormatter.format(dateObj);
		String recieptTxt = "£"+ this.amount + " paid by " +this.paymentMethod+ " using " + this.additional + " on " + today +
				", and the delivery address is " + this.fullAddress.toString();
		return recieptTxt;
	}

}

package coursework;

public class Customer extends User{
	private boolean paid;
	
	public Customer(int Id, String Username, String Name, Address Addr) {
		// TODO Auto-generated constructor stub
		super(Id, Username, Name, Addr, "customer");
		this.paid = false;
	}
}

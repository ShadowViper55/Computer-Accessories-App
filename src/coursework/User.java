package coursework;

public class User {
	private int Id;
	private String Username;
	private String Name;
	private Address Addr;
	private String role;
	private boolean paid;
	
	public User(int Id, String Username, String Name, Address Addr, String role) {
		// TODO Auto-generated constructor stub
		this.Id = Id;
		this.Username = Username;
		this.Name = Name;
		this.Addr = Addr;
		this.role = role;
		this.paid = false;
	}
	
	public int getId() {
		return Id;
	}
	
	public String getUsername() {
		return this.Username;
	}
	
	public String getName() {
		return Name;
	}
	
	public Address getAddr() {
		return Addr;
	}

	public void setAddr(Address addr) {
		this.Addr = addr;
	}

	public String getRole() {
		return this.role;
	}
	
	public void togglePaid() {
		this.paid = !this.paid;
	}

	public boolean isPaid() {
		return this.paid;
	}

	
	
	
	
	
	

}

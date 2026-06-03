package coursework;

public class Address {
	private int houseNum; 
	private String postcode;
	private String city;
	
	public Address(int houseNum, String postcode, String city) {
		// TODO Auto-generated method stub
		this.houseNum = houseNum;
		this.postcode = postcode;
		this.city = city;
	}
	
	public String toString() {
		String newAddress = this.houseNum + ", " +this.postcode + ", " + this.city;
		return newAddress;
	}

}

package coursework;

public class Keyboard extends Product{
	
	private DeviceType type;
	private String layout;
	
	public Keyboard(int barcode, String brand, String color, 
			ConnectivityType connectivity, int quantityInStock, double originalCost, 
			double retailPrice, ProductCategory category, DeviceType type , String layout) {
		
		// TODO Auto-generated constructor stub
		super(barcode, brand, color, connectivity, quantityInStock, originalCost, retailPrice, category); 
		this.type = type;
		this.layout = layout;
	}
	
	public Keyboard(Object[] data) {
		super((int)data[0], (String)data[3], (String)data[4], (ConnectivityType)data[5], (int)data[6], 
				(double)data[7], (double)data[8], ProductCategory.KEYBOARD); 
		if(data[2].equals("standard")) {
			this.type = DeviceType.STANDARD;
		}
		else {
			this.type = DeviceType.FLEXIBLE;
		}
		
		this.layout = (String)data[9];
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub

		return (this.getBarcode() + ", " + this.getCategory().toString().toLowerCase() + ", " 
		+ this.type.toString().toLowerCase() + ", " + this.getBrand() + ", " + this.getColor() 
		+ ", " + this.getConnectivity().toString().toLowerCase() + ", " + this.getQuantityInStock() 
		+ ", " + this.getOriginalCost() + ", " + this.getRetailPrice() + ", " + this.layout);
	}
	
	public Object[] makeArray(String user) {
		Object[] data;
		if (user.equals("customer")) {
			data = new Object[] {this.getBarcode(), this.getCategory().toString().toLowerCase(), 
					this.type.toString().toLowerCase(), this.getBrand(), this.getColor(), this.getConnectivity(), 
					this.getQuantityInStock(), this.getRetailPrice(), this.layout};
		}
		else {
			data = new Object[] {this.getBarcode(), this.getCategory().toString().toLowerCase(), 
					this.type.toString().toLowerCase(), this.getBrand(), this.getColor(), this.getConnectivity(), 
					this.getQuantityInStock(), this.getOriginalCost(), this.getRetailPrice(), this.layout};
		}
		
		return data;
	}

}

package coursework;

public class Mouse extends Product{
	
	private DeviceType type;
	private int buttonCount;
	
	public Mouse(int barcode, String brand, String color, 
			ConnectivityType connectivity, int quantityInStock, double originalCost, 
			double retailPrice, ProductCategory category, DeviceType type , int buttonCount) {
		
		// TODO Auto-generated constructor stub
		super(barcode, brand, color, connectivity, quantityInStock, originalCost, retailPrice, category); 
		this.type = type;
		this.buttonCount = buttonCount;
		
	}
	
	public Mouse(Object[] data) {
		super((int)data[0], (String)data[3], (String)data[4], (ConnectivityType)data[5], (int)data[6], 
				(double)data[7], (double)data[8], ProductCategory.MOUSE); 
		if(data[2].equals("standard")) {
			this.type = DeviceType.STANDARD;
		}
		else {
			this.type = DeviceType.GAMING;
		}
		
		this.buttonCount = (int)data[9];
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return (this.getBarcode() + ", " + this.getCategory().toString().toLowerCase() + ", " 
				+ this.type.toString().toLowerCase() + ", " + this.getBrand() + ", " + this.getColor() 
				+ ", " + this.getConnectivity().toString().toLowerCase() + ", " + this.getQuantityInStock() 
				+ ", " + this.getOriginalCost() + ", " + this.getRetailPrice() + ", " + this.buttonCount);
	}
	
	public Object[] makeArray(String user) {
		Object[] data;
		if (user.equals("customer")) {
			data = new Object[] {this.getBarcode(), this.getCategory().toString().toLowerCase(), 
					this.type.toString().toLowerCase(), this.getBrand(), this.getColor(), this.getConnectivity(), 
					this.getQuantityInStock(), this.getRetailPrice(), this.buttonCount};
		}
		else {
			data = new Object[] {this.getBarcode(), this.getCategory().toString().toLowerCase(), 
					this.type.toString().toLowerCase(), this.getBrand(), this.getColor(), this.getConnectivity(), 
					this.getQuantityInStock(), this.getOriginalCost(), this.getRetailPrice(), this.buttonCount};
		}
		
		return data;
	}

}

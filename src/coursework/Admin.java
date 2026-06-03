package coursework;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Admin extends User{
	
	public Admin(int Id, String Username, String Name, Address Addr) {
		// TODO Auto-generated constructor stub
		super(Id, Username, Name, Addr, "admin");
	}
	
	public static void addProduct(String barcode, String productCategory, String deviceType,
			String brand, String colour, String connectivity, String quantity,
			String originalCost, String retailPrice, String additional) throws IOException {
		String data = barcode +", "+ productCategory.toLowerCase() +", "+ deviceType.toLowerCase() +", "+ 
				brand +", "+ colour +", "+ connectivity.toLowerCase() +", "+
				quantity +", "+ originalCost +", "+ retailPrice +", "+ additional;
		// appends new item to the end of the file
		FileReader StockData = new FileReader("Stock.txt");
		BufferedReader Reader = new BufferedReader(StockData);
		String line = null;
		boolean check = false;
		// makes sure the product isn't already in the file
		while((line = Reader.readLine()) != null) {
			if(line.equals(data)) {
				check = true;
			}
		}
		if(check == false) {
			FileWriter outputFile = new FileWriter("Stock.txt", true);
			BufferedWriter Writer = new BufferedWriter(outputFile);
			Writer.write("\n"+data);
			Writer.close();
		}
		Reader.close();
	}

}

package coursework;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class FileEditor {

	public FileEditor() {
		// TODO Auto-generated constructor stub
	}
	
	public static ArrayList<Product> readStockFile() throws NumberFormatException, IOException {
		String[] details;
		// opens file for reading
		FileReader StockData = new FileReader("Stock.txt");
		BufferedReader Reader = new BufferedReader(StockData);
		String line = null;
		// adds all items to an ArrayList and returns it
		ArrayList<Product> Stock = new ArrayList<Product>();
		while((line = Reader.readLine()) != null) {
			details = line.split(", ");
			if(details[1].equals("mouse")) {		
				Mouse newMouse = new Mouse(Integer.parseInt(details[0]), details[3], 
						details[4], ConnectivityType.valueOf(details[5].toUpperCase()), 
						Integer.parseInt(details[6]), Double.parseDouble(details[7]), 
						Double.parseDouble(details[8]), ProductCategory.valueOf(details[1].toUpperCase()),
						DeviceType.valueOf(details[2].toUpperCase()), Integer.parseInt(details[9]));
				Stock.add(newMouse);
			}
			else {
				Keyboard newKeyboard = new Keyboard(Integer.parseInt(details[0]), details[3], 
						details[4], ConnectivityType.valueOf(details[5].toUpperCase()), 
						Integer.parseInt(details[6]), Double.parseDouble(details[7]), 
						Double.parseDouble(details[8]), ProductCategory.valueOf(details[1].toUpperCase()),
						DeviceType.valueOf(details[2].toUpperCase()), details[9]);
				Stock.add(newKeyboard);
			}
			
		}
		
		Reader.close();
		
        Collections.sort(Stock, Comparator.comparingDouble(Product::getRetailPrice)); 
        return Stock;
	}
	
	public static void editStock(ArrayList<Object[]> basket) throws IOException {
		ArrayList<Product> Stock = readStockFile();
		// clears file and rewrites new details
		FileWriter outputFile = new FileWriter("Stock.txt");
		BufferedWriter Writer = new BufferedWriter(outputFile);
		for(int i = 0; i < basket.size(); i++) {
			Object[] basketItem = (Object[]) basket.toArray()[i];
			for(Product item : Stock) {
				if(((Product) basketItem[0]).getBarcode() == item.getBarcode()) {
					item.setQuantityInStock(item.getQuantityInStock() - (int)basketItem[1]);
				}
			}	
		}
		for(Product item : Stock) {
			if(item == Stock.get(Stock.size()-1)) {
				Writer.write(item.toString());
			}
			else {
				Writer.write(item.toString() + "\n");
			}
			
		}
		Writer.close();
	}

}

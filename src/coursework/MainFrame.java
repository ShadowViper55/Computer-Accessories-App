package coursework;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.*;
import java.text.DecimalFormat;

import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SortOrder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import java.awt.Button;
import javax.swing.SpinnerListModel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JRadioButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JTable;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private int chosenUser;
	private JPanel contentPane;
	private JTextField barcodeTxt;
	private JTextField brandTxt;
	private JTextField colourTxt;
	private JTextField originalPriceTxt;
	private JTextField retailPriceTxt;
	private JTextField barcodeFilterTxt;
	private JTextField mouseBtnFilterTxt;
	private int maxCount = -1; 
	private JTable stockTable;
	private DefaultTableModel dtmStock;
	private JTable basketTable;
	private DefaultTableModel dtmBasket;
	private JTextField textField;
	private JSpinner quantityBought;
	private JLabel priceLbl;
	private double totalPrice;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	// method to filter text field inputs when inputting prices
	public void priceInput(KeyEvent e, JTextField txtField) {
		// increments max number of numbers after "." 
		// if backspace is clicked
		if(e.getKeyChar() == '\b' & maxCount > -1) {
			maxCount += 1;
		}
		
		// makes sure no extra numbers are added after "." 
		// when inputting in another text field
		if(txtField.getText().contains(".") && txtField.getText().length() > txtField.getText().indexOf(".") + 2) {
			e.consume();
		}
		
		if(!((e.getKeyChar() == '.') || (Character.isDigit(e.getKeyChar())))) {
			// makes it so the input doesn't go through
			e.consume();
		}
		else if(e.getKeyChar() == '.' & txtField.getText().contains(".")) {
			// makes sure there is only one "." 
			e.consume();
		}
		else if(e.getKeyChar() == '.' & !txtField.getText().contains(".")) {
			// sets a limit for how many digits can go after "."
			maxCount = 2;
		}
		else if(e.getKeyChar() != '.' & !txtField.getText().contains(".")) {
			// removes max number of numbers after "." 
			maxCount = -1;
		}
		else if(e.getKeyChar() != '.' & txtField.getText().contains(".")) {
			// decreases the number of available numbers after "." else 
			if(maxCount == 0) {
				e.consume();
			}
			else {
				maxCount -= 1;
			}
		}
	}
	
	/**
	 * Create the frame.
	 */
	public MainFrame() throws IOException{
		
		ArrayList<String> usernames = new ArrayList<String>();
		ArrayList<String> accountType = new ArrayList<String>();
		ArrayList<User> userAccounts = new ArrayList<User>();
		ArrayList<DeviceType> keyboardCategories = new ArrayList<DeviceType>();
		ArrayList<Object[]> basket = new ArrayList<Object[]>();
		
		List<RowFilter<Object,Object>> filters = new ArrayList<RowFilter<Object,Object>>();
		filters.add(RowFilter.regexFilter("",0));
		filters.add(RowFilter.regexFilter("",7));
		keyboardCategories.add(DeviceType.STANDARD);
		keyboardCategories.add(DeviceType.FLEXIBLE);
		
		// used to make prices have a maximum of 2 dp
		DecimalFormat decimalForm = new DecimalFormat("0.00");
		totalPrice = 0.0;
		
		// read accounts from the UserAccounts text file
		String[] details;
		FileReader Users = new FileReader("UserAccounts.txt");
		BufferedReader Reader = new BufferedReader(Users);
		String line = null;
		
		ArrayList<DeviceType> mouseCategories = new ArrayList<DeviceType>();
		mouseCategories.add(DeviceType.STANDARD);
		mouseCategories.add(DeviceType.GAMING);
		
		while((line = Reader.readLine()) != null) {
			details = line.split(", ");
			Address userAddress = new Address(Integer.parseInt(details[3]), details[4], details[5]);
			
			if(details[details.length - 1] == "admin") {
				Admin adminAccount =  new Admin(Integer.parseInt(details[0]), details[1], details[2], userAddress);
				userAccounts.add(adminAccount);
			}
			else {
				Customer customerAccount =  new Customer(Integer.parseInt(details[0]), details[1], details[2], userAddress);
				userAccounts.add(customerAccount);
			}
			
			usernames.add(details[1]);
			accountType.add(details[details.length-1]);
			
		}
		Reader.close();
		
		// read products from the Stock text file
		ArrayList<Product> Stock = FileEditor.readStockFile();
		
        
		// frames //
		// Login
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 682, 415);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setFont(new Font("Tahoma", Font.PLAIN, 16));
		tabbedPane.setBounds(10, 10, 648, 358);
		contentPane.add(tabbedPane);
		
		JPanel loginPanel = new JPanel();
		tabbedPane.addTab("Login", null, loginPanel, null);
		loginPanel.setLayout(null);
		
		JComboBox comboBox = new JComboBox(usernames.toArray());
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 30));
		comboBox.setBounds(150, 47, 342, 93);
		loginPanel.add(comboBox);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(253, 165, 136, 37);
		loginPanel.add(btnNewButton);
		
		// initialise panels
		JPanel viewStock = new JPanel();
		JPanel addStockPanel = new JPanel();
		JPanel basketPanel = new JPanel();
		
		// initialise components
		JButton btnNewButton_1 = new JButton("Logout");
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		JComboBox productDropdown = new JComboBox(ProductCategory.values());
		
		JSpinner mouseButtons = new JSpinner();
		mouseButtons.setFont(new Font("Tahoma", Font.PLAIN, 20));
		mouseButtons.setBounds(494, 102, 125, 33);
		mouseButtons.setModel(new SpinnerNumberModel(Integer.valueOf(2), Integer.valueOf(2), null, Integer.valueOf(1)));
		
		JLabel quantityLabel = new JLabel("Quantity");
		quantityLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		quantityLabel.setBounds(340, 145, 150, 32);
		
		JSpinner quantitySpinner = new JSpinner();
		quantitySpinner.setFont(new Font("Tahoma", Font.PLAIN, 20));
		quantitySpinner.setBounds(494, 145, 125, 33);
		quantitySpinner.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
		
		JComboBox deviceDropdown = new JComboBox(mouseCategories.toArray());
		JComboBox deviceDropdown2 = new JComboBox(keyboardCategories.toArray());
		
		
		JRadioButton UKButton = new JRadioButton("UK");
		UKButton.setSelected(true);
		JRadioButton USButton = new JRadioButton("US");
		
		JLabel layoutTxt = new JLabel("Layout");
		layoutTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
		layoutTxt.setBounds(340, 102, 150, 32);
		
		JLabel mouseButtonTxt = new JLabel("Mouse Buttons");
		mouseButtonTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
		mouseButtonTxt.setBounds(340, 102, 150, 32);
		
		JButton addButton = new JButton("Add");
		addButton.setFont(new Font("Tahoma", Font.PLAIN, 17));
		addButton.setBounds(10, 288, 111, 33);
		
		JLabel quantityLbl = new JLabel("Quantity:");
		quantityLbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
		quantityLbl.setBounds(321, 279, 125, 33);
		
		quantityBought = new JSpinner();
		quantityBought.setFont(new Font("Tahoma", Font.PLAIN, 20));
		quantityBought.setBounds(385, 282, 125, 33);

		JButton basketBtn = new JButton("Add To Basket");
		basketBtn.setFont(new Font("Tahoma", Font.PLAIN, 10));
		basketBtn.setBounds(520, 282, 100, 33);
		
		JComboBox ConnectionDropdown = new JComboBox(ConnectivityType.values());
		
		// Button events //
		// Login Button
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// gets logged in users username
				chosenUser = comboBox.getSelectedIndex();
				tabbedPane.addTab("View Products", null, viewStock, null);
				viewStock.setLayout(null);
				
				JScrollPane scrollPane = new JScrollPane();
				if(accountType.toArray()[chosenUser].equals("admin")) {
					scrollPane.setBounds(10, 10, 560, 304);
				}
				else {
					scrollPane.setBounds(10, 10, 560, 263);
				}
				// adds table to view stock
				viewStock.add(scrollPane);
				
				stockTable = new JTable();
				scrollPane.setViewportView(stockTable);
				
				dtmStock = new DefaultTableModel();
				stockTable.setFont(new Font("Tahoma", Font.PLAIN, 10));
				stockTable.setModel(dtmStock);
				
				// initialise table row sorter
				final TableRowSorter<TableModel> sorter = new TableRowSorter<TableModel>(dtmStock);
				sorter.setSortsOnUpdates(true);
				sorter.setRowFilter(RowFilter.andFilter(filters));
				
				stockTable.setUpdateSelectionOnSort(true);
				stockTable.setRowSorter(sorter);
				
				if(accountType.toArray()[chosenUser].equals("admin")) {
					// administrator 
					dtmStock.setColumnIdentifiers(new Object[] {"Barcode", "Product", "Type",
							"Brand", "Colour", "Connectivity", "Quantity", "Original Cost", 
							"Retail Price", "Additional"});
					// Sort table by retail price ascending
					
					// create add product panel
					tabbedPane.addTab("Add Product", null, addStockPanel, null);
					addStockPanel.setLayout(null);
					
					JLabel lblNewLabel_1 = new JLabel("Barcode");
					lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1.setBounds(10, 16, 63, 32);
					addStockPanel.add(lblNewLabel_1);
					
					barcodeTxt = new JTextField();
					// filter to remove inputs which aren't a number and 
					// limits the number of characters
					barcodeTxt.addKeyListener(new KeyAdapter() {
						@Override
						public void keyTyped(KeyEvent e) {
							if(barcodeTxt.getText().length() >= 6 || !Character.isDigit(e.getKeyChar())) {
								// makes it so the input doesn't go through
								e.consume();
							}
						}
					});
					barcodeTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
					barcodeTxt.setBounds(164, 16, 125, 33);
					addStockPanel.add(barcodeTxt);
					barcodeTxt.setColumns(10);
					
					JLabel lblNewLabel_1_1 = new JLabel("Product Category");
					lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1.setBounds(10, 59, 150, 32);
					addStockPanel.add(lblNewLabel_1_1);
					
					
					productDropdown.setBounds(164, 59, 125, 33);
					addStockPanel.add(productDropdown);
					
					addStockPanel.add(quantitySpinner);
					if(productDropdown.getSelectedItem() == ProductCategory.KEYBOARD) {
						deviceDropdown2.setBounds(164, 102, 125, 33);
						addStockPanel.add(deviceDropdown2);
						
						addStockPanel.add(layoutTxt);
						addStockPanel.add(quantityLabel);
						
						UKButton.setBounds(494, 102, 50, 33);
						addStockPanel.add(UKButton);
						
						USButton.setBounds(574, 102, 50, 33);
						addStockPanel.add(USButton);
						
						UKButton.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								USButton.setSelected(false);
								UKButton.setSelected(true);
							}
						 });
						
						USButton.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								UKButton.setSelected(false);
								USButton.setSelected(true);
							}
						});
					}
					else {
						deviceDropdown.setBounds(164, 102, 125, 33);
						addStockPanel.add(deviceDropdown);
						
						JSpinner mouseButtons = new JSpinner();
						mouseButtons.setFont(new Font("Tahoma", Font.PLAIN, 20));
						mouseButtons.setBounds(494, 102, 125, 33);
						mouseButtons.setModel(new SpinnerNumberModel(Integer.valueOf(2), Integer.valueOf(2), null, Integer.valueOf(1)));
						addStockPanel.add(mouseButtons);
						
					}
					
					JLabel lblNewLabel_2_1 = new JLabel("£");
					lblNewLabel_2_1.setBounds(475, 63, 63, 23);
					lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
					addStockPanel.add(lblNewLabel_2_1);
					
					addStockPanel.add(addButton);
					
					JLabel lblNewLabel_1_1_2 = new JLabel("Connection Type");
					lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_2.setBounds(10, 231, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_2);
					
					JLabel lblNewLabel_1_1_3 = new JLabel("Original Price");
					lblNewLabel_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_3.setBounds(340, 16, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_3);
					
					JLabel lblNewLabel_1_1_4 = new JLabel("Retail Price");
					lblNewLabel_1_1_4.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_4.setBounds(340, 59, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_4);
					
					JLabel lblNewLabel_1_1_5 = new JLabel("Device Type");
					lblNewLabel_1_1_5.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_5.setBounds(10, 102, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_5);
					
					JLabel lblNewLabel_1_1_6 = new JLabel("Brand");
					lblNewLabel_1_1_6.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_6.setBounds(10, 145, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_6);
					
					
					JLabel lblNewLabel_1_1_8 = new JLabel("Colour");
					lblNewLabel_1_1_8.setFont(new Font("Tahoma", Font.PLAIN, 17));
					lblNewLabel_1_1_8.setBounds(10, 188, 150, 32);
					addStockPanel.add(lblNewLabel_1_1_8);
					
					JLabel lblNewLabel_2_1_1 = new JLabel("£");
					lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
					lblNewLabel_2_1_1.setBounds(475, 20, 63, 23);
					addStockPanel.add(lblNewLabel_2_1_1);
					
					brandTxt = new JTextField();
					brandTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
					brandTxt.setColumns(10);
					brandTxt.setBounds(164, 145, 125, 33);
					addStockPanel.add(brandTxt);
					
					colourTxt = new JTextField();
					colourTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
					colourTxt.setColumns(10);
					colourTxt.setBounds(164, 188, 125, 33);
					addStockPanel.add(colourTxt);
					
					ConnectionDropdown.setBounds(164, 231, 125, 33);
					addStockPanel.add(ConnectionDropdown);
					
					originalPriceTxt = new JTextField();
					originalPriceTxt.addKeyListener(new KeyAdapter() {
						@Override
						public void keyTyped(KeyEvent e) { 
							// makes sure the price is written correctly
							priceInput(e, originalPriceTxt);
						}
					});
					originalPriceTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
					originalPriceTxt.setColumns(10);
					originalPriceTxt.setBounds(494, 16, 125, 33);
					addStockPanel.add(originalPriceTxt);
					
					retailPriceTxt = new JTextField();
					retailPriceTxt.addKeyListener(new KeyAdapter() {
						@Override
						public void keyTyped(KeyEvent e) { 
							// 
							priceInput(e, retailPriceTxt);
						}
					});
					retailPriceTxt.setFont(new Font("Tahoma", Font.PLAIN, 17));
					retailPriceTxt.setColumns(10);
					retailPriceTxt.setBounds(494, 59, 125, 33);
					addStockPanel.add(retailPriceTxt);
					
					
					
				}
				else {
					// Customer
					dtmStock.setColumnIdentifiers(new Object[] {"Barcode", "Product", "Type",
							"Brand", "Colour", "Connectivity", "Quantity", "Retail Price", "Additional"});
					// Sort table by retail price ascending
					
					// Filter text box
					barcodeFilterTxt = new JTextField();
					barcodeFilterTxt.setBounds(80, 285, 104, 27);
					barcodeFilterTxt.setColumns(10);
					viewStock.add(barcodeFilterTxt);
					
					mouseBtnFilterTxt = new JTextField();
					mouseBtnFilterTxt.setBounds(275, 282, 40, 33);
					mouseBtnFilterTxt.setColumns(10);
					viewStock.add(mouseBtnFilterTxt);
					
					JLabel barcodeLookup = new JLabel("Barcode:");
					barcodeLookup.setFont(new Font("Tahoma", Font.PLAIN, 17));
					barcodeLookup.setBounds(10, 282, 80, 27);
					viewStock.add(barcodeLookup);
					
					JLabel mouseBtnLbl = new JLabel("Mouse Btns:");
					mouseBtnLbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
					mouseBtnLbl.setBounds(190, 279, 125, 33);
					viewStock.add(mouseBtnLbl);
					barcodeFilterTxt.addKeyListener(new KeyAdapter() {
						@Override
						public void keyTyped(KeyEvent e) {
							String text;
							if(barcodeFilterTxt.getText().length() >= 6 || (!Character.isDigit(e.getKeyChar()) 
									& !(e.getKeyChar() == '\b'))) {
								// makes it so the input doesn't go through
								e.consume();
							}
							else {
								if(e.getKeyChar() == '\b') {
									text = barcodeFilterTxt.getText() + e.getKeyChar();
									text = text.substring(0, text.length()-1);
									
									if(text.length() != 0) {
										filters.remove(0);
										filters.add(0, RowFilter.regexFilter(text,0));
									}
									else {
										filters.remove(0);
										filters.add(0, RowFilter.regexFilter("",0));
									}
								}
								else {
									filters.remove(0);
									text = barcodeFilterTxt.getText() + e.getKeyChar();
									filters.add(0, RowFilter.regexFilter(text,0));
								}

						        sorter.setRowFilter(RowFilter.andFilter(filters));

							}
						}
					});
					
					mouseBtnFilterTxt.addKeyListener(new KeyAdapter() {
						@Override
						public void keyTyped(KeyEvent e) {
							String text;
							if(!Character.isDigit(e.getKeyChar()) & !(e.getKeyChar() == '\b')) {
								// makes it so the input doesn't go through
								e.consume();
							}
							else {
								if(e.getKeyChar() == '\b') {
									text = mouseBtnFilterTxt.getText() + e.getKeyChar();
									text = text.substring(0, text.length()-1);
									if(text.length() != 0) {
										filters.remove(1);
										filters.add(1, RowFilter.regexFilter(text,8));
									}
									else {
										filters.remove(1);
										filters.add(1, RowFilter.regexFilter("",8));
									}
								}
								else {
									filters.remove(1);
									text = barcodeFilterTxt.getText() + e.getKeyChar();
									filters.add(1, RowFilter.regexFilter(text,8));
								}
								
						        sorter.setRowFilter(RowFilter.andFilter(filters));
							}
							
						}
					});
					tabbedPane.addTab("Basket", null, basketPanel, null);
					basketPanel.setLayout(null);
					

					JScrollPane scrollPane_1 = new JScrollPane();
					scrollPane_1.setBounds(10, 10, 623, 250);
					basketPanel.add(scrollPane_1);
					
					basketTable = new JTable();
					scrollPane_1.setViewportView(basketTable);
					
					dtmBasket = new DefaultTableModel();
					basketTable.setFont(new Font("Tahoma", Font.PLAIN, 10));
					basketTable.setModel(dtmBasket);
					
					dtmBasket.setColumnIdentifiers(new Object[] {"Barcode", "Product", "Type",
							"Brand", "Colour", "Connectivity", "Quantity", "Price", "Additional"});
				
					JButton emptyBasketBtn = new JButton("Empty Basket");
					emptyBasketBtn.setFont(new Font("Tahoma", Font.PLAIN, 12));
					emptyBasketBtn.setBounds(10, 276, 113, 38);
					basketPanel.add(emptyBasketBtn);
					
					emptyBasketBtn.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) { 
							basket.clear();
							totalPrice = 0.00;
							priceLbl.setText("Total:£"+ decimalForm.format(totalPrice));
							dtmBasket.setRowCount(0);
						}
					});
					priceLbl = new JLabel("Total:£"+decimalForm.format(totalPrice));
					priceLbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
					priceLbl.setBounds(130, 276, 125, 33);
					basketPanel.add(priceLbl);
					
					JButton purchaseBtn = new JButton("Checkout");
					purchaseBtn.setFont(new Font("Tahoma", Font.PLAIN, 12));
					purchaseBtn.setBounds(520, 276, 113, 38);
					
					// purchasing products
					purchaseBtn.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							if(dtmBasket.getRowCount() > 0) {
								// displays paymentFrame to pay for the items
								PurchaseFrame payment = new PurchaseFrame((Customer) userAccounts.toArray()[chosenUser], 
										Double.parseDouble(decimalForm.format(totalPrice)), dtmBasket, basket);
								payment.setVisible(true);
								// when the payment frame is closed
								payment.addWindowListener(new WindowAdapter(){
							        public void windowClosed(WindowEvent e){
							        	// checks if the user has paid and sets everything to 
							        	// it's default values
							        	if(userAccounts.get(chosenUser).isPaid()) {
							        		dtmBasket.setRowCount(0);
								            totalPrice = 0.0;
								            priceLbl.setText("Total:£"+ decimalForm.format(totalPrice));
								            try {
												FileEditor.editStock(basket);
											} catch (IOException e1) {
												// TODO Auto-generated catch block
												e1.printStackTrace();
											}
								            basket.clear();
								            Stock.clear();
								            // updates table of products
								            dtmStock.setRowCount(0);
								            try {
												Stock.addAll(FileEditor.readStockFile());
											} catch (NumberFormatException | IOException e1) {
												// TODO Auto-generated catch block
												e1.printStackTrace();
											}
								            Collections.sort(Stock, Comparator.comparingDouble(Product::getRetailPrice)); 
								            for(Product item : Stock) {
												if(item.getCategory() == ProductCategory.KEYBOARD) {
													dtmStock.addRow(((Keyboard) item).makeArray((String) accountType.toArray()[chosenUser]));
												}
												else {
													dtmStock.addRow(((Mouse) item).makeArray((String) accountType.toArray()[chosenUser]));
												}
												
											}
								            basketPanel.updateUI();
								            userAccounts.get(chosenUser).togglePaid();
							        	}
							        	viewStock.remove(quantityLbl); 
							        	viewStock.remove(quantityBought); 
							        	viewStock.remove(basketBtn);
							        	viewStock.updateUI();
							            
							        }
							    });
							}
							else {
								JOptionPane.showMessageDialog(null, "The basket is empty!",null, JOptionPane.ERROR_MESSAGE);
							}
							
							
						}
					});
					basketPanel.add(purchaseBtn);
				}
				
				for(Product item : Stock) {
					if(item.getCategory() == ProductCategory.KEYBOARD) {
						dtmStock.addRow(((Keyboard) item).makeArray((String) accountType.toArray()[chosenUser]));
					}
					else {
						dtmStock.addRow(((Mouse) item).makeArray((String) accountType.toArray()[chosenUser]));
					}
					
				}
				
				// Makes it so the user can only select one row and not editable
				stockTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				stockTable.setDefaultEditor(Object.class, null);
				
				// Setting table column widths
				stockTable.getColumnModel().getColumn(0).setPreferredWidth(50);
				stockTable.getColumnModel().getColumn(1).setPreferredWidth(48);
				stockTable.getColumnModel().getColumn(2).setPreferredWidth(46);
				stockTable.getColumnModel().getColumn(3).setPreferredWidth(55);
				stockTable.getColumnModel().getColumn(4).setPreferredWidth(38);
				stockTable.getColumnModel().getColumn(5).setPreferredWidth(72);
				stockTable.getColumnModel().getColumn(6).setPreferredWidth(50);
				if(accountType.toArray()[chosenUser].equals("admin")) {
					stockTable.getColumnModel().getColumn(7).setPreferredWidth(77);
					stockTable.getColumnModel().getColumn(8).setPreferredWidth(80);
					stockTable.getColumnModel().getColumn(9).setPreferredWidth(53);		
				}
				else {
					stockTable.getColumnModel().getColumn(7).setPreferredWidth(65);
					stockTable.getColumnModel().getColumn(8).setPreferredWidth(53);
					// makes it so whenever a table row is clicked you can buy it
					stockTable.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent e) {
							int quantity;
							viewStock.remove(quantityBought);
							viewStock.remove(quantityLbl);
							viewStock.remove(basketBtn);
							quantity = (int) stockTable.getValueAt(stockTable.getSelectedRow(), 6);
		
							if(quantity != 0) {
								quantityBought.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), 
										Integer.valueOf(quantity), Integer.valueOf(1)));
								viewStock.add(quantityBought);
								viewStock.add(quantityLbl);
								viewStock.add(basketBtn);
								viewStock.updateUI();
							}
							else {
								;
							}
							
						}
					});
					
					
				}
				
				btnNewButton_1.setBounds(253, 212, 136, 37);
				loginPanel.add(btnNewButton_1);
				btnNewButton.setEnabled(false);
				
			
			}
		});
		
		// Logout Button
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { 
				if(dtmStock.getRowCount() > 0) {
					dtmStock.setRowCount(0);
				}
				filters.remove(0);
				filters.add(0, RowFilter.regexFilter("",0));
				filters.remove(1);
				filters.add(1, RowFilter.regexFilter("",8));
				basket.clear();
				totalPrice = 0.0;
				viewStock.removeAll();
				basketPanel.removeAll();
				tabbedPane.remove(viewStock);
				tabbedPane.remove(basketPanel);
				addStockPanel.removeAll();
				tabbedPane.remove(addStockPanel);
				btnNewButton.setEnabled(true);
				loginPanel.remove(btnNewButton_1);
				
			}
		});
		addButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean duplicateBarcode = false;
				for(int row = 0;row<stockTable.getRowCount();row++) {
					if(!barcodeTxt.getText().equals("")) {
						if((int)stockTable.getValueAt(row, 0) == Integer.parseInt(barcodeTxt.getText())) {
							duplicateBarcode = true;
						}
					}
					
				}
				if(!duplicateBarcode) {
					if(!(barcodeTxt.getText().equals("") || barcodeTxt.getText().length() < 6 || brandTxt.getText().trim().equals("") 
							|| colourTxt.getText().trim().equals("") || originalPriceTxt.getText().equals("")
							|| retailPriceTxt.getText().equals(""))) {
						try {
							Object additionalInfo;
							
							if(productDropdown.getSelectedItem() == ProductCategory.KEYBOARD) {
								if(UKButton.isSelected()) {
									additionalInfo = "UK";
								}
								else {
									additionalInfo = "US";
								}
								Admin.addProduct(barcodeTxt.getText(), productDropdown.getSelectedItem().toString(), 
										deviceDropdown.getSelectedItem().toString(), brandTxt.getText(), colourTxt.getText(), 
										ConnectionDropdown.getSelectedItem().toString(), quantitySpinner.getValue().toString(), 
										originalPriceTxt.getText(), retailPriceTxt.getText(), (String) additionalInfo);
								JOptionPane.showMessageDialog(null, "Successfully added keyboard");
							}
							else {
								Admin.addProduct(barcodeTxt.getText(), productDropdown.getSelectedItem().toString(), 
										deviceDropdown.getSelectedItem().toString(), brandTxt.getText(), colourTxt.getText(), 
										ConnectionDropdown.getSelectedItem().toString(), quantitySpinner.getValue().toString(), 
										originalPriceTxt.getText(), retailPriceTxt.getText(), mouseButtons.getValue().toString());
								additionalInfo = mouseButtons.getValue();
								JOptionPane.showMessageDialog(null, "Successfully added mouse");
							}
							Object[] data = {Integer.parseInt(barcodeTxt.getText()), 
									productDropdown.getSelectedItem().toString().toLowerCase(), 
									deviceDropdown.getSelectedItem().toString().toLowerCase(), brandTxt.getText(), 
									colourTxt.getText(), ConnectionDropdown.getSelectedItem(), quantitySpinner.getValue(), 
									Double.parseDouble(originalPriceTxt.getText()), Double.parseDouble(retailPriceTxt.getText())
									, additionalInfo};
							
							
							if(productDropdown.getSelectedItem().equals(ProductCategory.KEYBOARD)) {
								Keyboard newKeyboard = new Keyboard(data);
								Stock.add(newKeyboard);
							}
							else {
								Mouse newMouse = new Mouse(data);
								Stock.add(newMouse);
							}
							Collections.sort(Stock, Comparator.comparingDouble(Product::getRetailPrice)); 
							dtmStock.setRowCount(0);
							for(Product item : Stock) {
								if(item.getCategory() == ProductCategory.KEYBOARD) {
									dtmStock.addRow(((Keyboard) item).makeArray((String) accountType.toArray()[chosenUser]));
								}
								else {
									dtmStock.addRow(((Mouse) item).makeArray((String) accountType.toArray()[chosenUser]));
								}
								
							}
							
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
					}
					else {
						JOptionPane.showMessageDialog(null, "Missing information.", null, JOptionPane.ERROR_MESSAGE);
					}
				}
				else {
					JOptionPane.showMessageDialog(null, "There is already a product with the same barcode.");
				}
			}
		});
		
		basketBtn.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				Object[] basketItem = new Object[2]; 
				boolean duplicate = false;
				boolean stop = false;
				int basketIndex = -1; 
				
				if((int) quantityBought.getValue() <=(int) stockTable.getValueAt(stockTable.getSelectedRow(), 6) &
						((int)quantityBought.getValue()>0)) {
					for(Product item : Stock) {
						if(item.getBarcode() == (int) stockTable.getValueAt(stockTable.getSelectedRow(), 0)) {
							basketItem[0] = item;
							basketItem[1] = (int)quantityBought.getValue();
							for(Object[] Element : basket) {
								if(((Product) Element[0]).getBarcode() == item.getBarcode()) {
									basketIndex = basket.indexOf(Element);
									if(((int) basketItem[1] + (int) Element[1]) > item.getQuantityInStock()) {
										JOptionPane.showMessageDialog(null, "Invalid quantity to be added, only " 
									+ (item.getQuantityInStock() - (int) dtmBasket.getValueAt(basketIndex, 6)) 
									+ " availble in stock!", null, JOptionPane.ERROR_MESSAGE);
										stop = true;
									}
									else {
										Element[1] = (int) basketItem[1] + (int) Element[1];
										duplicate = true;
									}
								}
							}

							Object[] data;
							if(!stop) {
								if(duplicate == false) {
									basket.add(basketItem);
									
									if(item.getCategory().equals(ProductCategory.KEYBOARD)) {
										data = ((Keyboard) item).makeArray("customer");
									}
									else {
										data = ((Mouse) item).makeArray("customer");
									}
									
									data[6] = quantityBought.getValue();
									data[7] = Double.parseDouble(decimalForm.format((int)data[6]*(double)data[7]));
									totalPrice += (double) data[7];
									priceLbl.setText("Total:£"+ decimalForm.format(totalPrice));
									dtmBasket.addRow(data);
								}
								else {
									Object[] basketArray = basket.toArray();
									Object[] basketProduct = (Object[]) basketArray[basketIndex];
									Product basketItemAdded = (Product) basketProduct[0];

									if(basketItemAdded.getCategory().equals(ProductCategory.KEYBOARD)) {
										data = ((Keyboard) basketItemAdded).makeArray("customer");
									}
									else {
										data = ((Mouse) basketItemAdded).makeArray("customer");
									}
					
									data[6] = (int) quantityBought.getValue() + (int) dtmBasket.getValueAt(basketIndex, 6);
									data[7] = Double.parseDouble(decimalForm.format((int)data[6]*(double)data[7]));
									totalPrice += item.getRetailPrice() * (int)basketItem[1];
									priceLbl.setText("Total:£"+ decimalForm.format(totalPrice));
									dtmBasket.setValueAt(data[6], basketIndex, 6);
									dtmBasket.setValueAt(data[7], basketIndex, 7);
									basketPanel.updateUI();
									
								}
							}
							
							
							
							
						}
					}
				}
			}
		});
		
		// Drop down box interaction
		productDropdown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(productDropdown.getSelectedItem() == ProductCategory.KEYBOARD) {
					
					addStockPanel.remove(mouseButtonTxt);
					addStockPanel.remove(mouseButtons);
					UKButton.setBounds(494, 102, 50, 33);
					addStockPanel.add(UKButton);
					UKButton.setSelected(true);
					USButton.setSelected(false);
					
					USButton.setBounds(574, 102, 50, 33);
					addStockPanel.add(USButton);
					
					addStockPanel.add(layoutTxt);
					addStockPanel.remove(deviceDropdown);
					deviceDropdown.setBounds(164, 102, 125, 33);
					addStockPanel.add(deviceDropdown2);
					
					addStockPanel.updateUI();
				}
				else {
					addStockPanel.remove(layoutTxt);
					addStockPanel.remove(deviceDropdown2);
					addStockPanel.remove(UKButton);
					addStockPanel.remove(USButton);
					deviceDropdown.setBounds(164, 102, 125, 33);
					addStockPanel.add(deviceDropdown);
					
					
					addStockPanel.add(mouseButtonTxt);
					addStockPanel.add(mouseButtons);
					addStockPanel.updateUI();
				}
				
				
				
			}
		});
		
		
	}
}

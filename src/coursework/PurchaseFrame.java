package coursework;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class PurchaseFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField emailTxt;
	private JTextField cardNumTxt;
	private JTextField securityTxt;
	private Customer buyer;
	private double totalPrice;
	private String[] paymentMethod = {"PayPal", "Credit Card"};
	private Receipt newReceipt;

	public PurchaseFrame(Customer buyer, double totalPrice, DefaultTableModel basket, ArrayList<Object[]> basketArray) {
		this.buyer = buyer;
		// initialises window
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		JPanel paymentPane = new JPanel();
		paymentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(paymentPane);
		paymentPane.setLayout(null);
		
		JComboBox paymentSelect = new JComboBox(paymentMethod);
		paymentSelect.setBounds(138, 21, 126, 32);
		paymentPane.add(paymentSelect);
		
		JLabel paymentMethodLbl = new JLabel("Payment Method:");
		paymentMethodLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		paymentMethodLbl.setBounds(10, 25, 163, 21);
		paymentPane.add(paymentMethodLbl);
		
		JLabel emailLbl = new JLabel("Email Address:");
		emailLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		emailLbl.setBounds(10, 83, 117, 21);
				
		emailTxt = new JTextField();
		emailTxt.setBounds(138, 79, 126, 34);
		emailTxt.setColumns(10);
		paymentPane.add(emailLbl);
		paymentPane.add(emailTxt);
		
		JLabel totalPriceLbl = new JLabel("Total Price: £" + totalPrice);
		totalPriceLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		totalPriceLbl.setBounds(10, 186, 200, 21);
		paymentPane.add(totalPriceLbl);
		
		JLabel cardNumLbl = new JLabel("Card Number:");
		cardNumLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cardNumLbl.setBounds(10, 83, 117, 21);
		// adds validation so only numbers can be entered
		cardNumTxt = new JTextField();
		cardNumTxt.setColumns(10);
		cardNumTxt.setBounds(138, 79, 126, 34);
		cardNumTxt.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				if(cardNumTxt.getText().length() >= 6 || !Character.isDigit(e.getKeyChar())) {
					// makes it so the input doesn't go through
					e.consume();
				}
			}
		});
		
		JLabel securityLbl = new JLabel("Security Code:");
		securityLbl.setFont(new Font("Tahoma", Font.PLAIN, 16));
		securityLbl.setBounds(10, 142, 117, 21);
		
		securityTxt = new JTextField();
		securityTxt.setColumns(10);
		securityTxt.setBounds(138, 138, 126, 34);
		securityTxt.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				if(securityTxt.getText().length() >= 3 || !Character.isDigit(e.getKeyChar())) {
					// makes it so the input doesn't go through
					e.consume();
				}
			}
		});
		
		// processing payment
		JButton buyButton = new JButton("Buy");
		buyButton.setFont(new Font("Tahoma", Font.PLAIN, 17));
		buyButton.setBounds(10, 219, 133, 34);
		paymentPane.add(buyButton);
		
		buyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(paymentSelect.getSelectedItem() == "PayPal") {
					if(!emailTxt.getText().trim().equals("")) {
						PayPal payment = new PayPal(emailTxt.getText());
						newReceipt = payment.processPayment(totalPrice, buyer.getAddr());
						JOptionPane.showMessageDialog(null, newReceipt.toString());
						buyer.togglePaid();
						dispose();
					}
					else {
						JOptionPane.showMessageDialog(null, "Need to input an Email", 
								null, JOptionPane.ERROR_MESSAGE);
					}
				}
				else {
					if(!(cardNumTxt.getText().equals("")) & cardNumTxt.getText().length() == 6 & 
							!(securityTxt.getText().equals("")) & securityTxt.getText().length() == 3) {
						CreditCard payment = new CreditCard(Integer.parseInt(cardNumTxt.getText()));
						newReceipt = payment.processPayment(totalPrice, buyer.getAddr());
						JOptionPane.showMessageDialog(null, newReceipt.toString());
						buyer.togglePaid();
						dispose();
						
					}
					else {
						JOptionPane.showMessageDialog(null, "Invalid details", null, 
								JOptionPane.ERROR_MESSAGE);
					}
				}
				
				
			}
		});
		
		// event listener to find out which payment method is used
		paymentSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(paymentSelect.getSelectedItem() == "PayPal") {
					paymentPane.add(emailLbl);
					paymentPane.add(emailTxt);
					
					paymentPane.remove(cardNumLbl);
					paymentPane.remove(cardNumTxt);
					paymentPane.remove(securityLbl);
					paymentPane.remove(securityTxt);
				}
				else{
					paymentPane.remove(emailLbl);
					paymentPane.remove(emailTxt);
					
					paymentPane.add(cardNumLbl);
					paymentPane.add(cardNumTxt);
					paymentPane.add(securityLbl);
					paymentPane.add(securityTxt);
				}
				paymentPane.updateUI();
			}
		});
		
	}
}

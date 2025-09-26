package Frame;
import Entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class RestaurantFrame extends JFrame implements ActionListener {
    
    private JPanel panel;
    
    private JTextField dateField, customerIdField;
    private JLabel dateLabel, customerIdLabel;
    
    private JLabel title, phone, menuLabel, totalOrdersLabel, totalBillLabel;
    private JTextArea billArea;
    private JScrollPane scroll;
    
    private JButton btnShowOrder, btnClear, btnExit, btnConfirm; 
    private JCheckBox cbPizza, cbBurger, cbCoffee, cbJuice;
    
    private int totalOrders = 0;
    private int totalBill = 0;

    private Stack<Order> orderStack = new Stack<>();

    Font f1, f2;

    public RestaurantFrame() {
        super("Restaurant Billing Management");
        super.setBounds(400, 100, 750, 750);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 240));

        f1 = new Font("Cambria", Font.BOLD, 28);
        f2 = new Font("Cambria", Font.PLAIN, 18);
        
       
        dateLabel = new JLabel("Date:");
        dateLabel.setBounds(30, 10, 100, 30);
        dateLabel.setFont(f2);
        panel.add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(100, 10, 100, 30);
        dateField.setFont(f2);
        panel.add(dateField);
       

        
        customerIdLabel = new JLabel("Customer ID:");
        customerIdLabel.setBounds(400, 10, 150, 30);
        customerIdLabel.setFont(f2);
        panel.add(customerIdLabel);

        customerIdField = new JTextField();
        customerIdField.setBounds(530, 10, 150, 30);
        customerIdField.setFont(f2);
        panel.add(customerIdField);
        
        
        
        title = new JLabel("MSH_J RESTAURANT");
        title.setBounds(250, 40, 500, 40); 
        title.setFont(f1);
        title.setForeground(Color.BLUE);
        panel.add(title);

        
        phone = new JLabel("Phone: 01234-567890");
        phone.setBounds(230, 80, 300, 30); 
        phone.setFont(f2);
        phone.setForeground(Color.RED);
        panel.add(phone);

        
        Font menuFont = new Font("Cambria", Font.BOLD, 22);
        menuLabel = new JLabel("------ MENU ------");
        menuLabel.setBounds(220, 130, 220, 30); 
        menuLabel.setFont(menuFont); 
        panel.add(menuLabel);
        

        
        cbPizza = new JCheckBox("Pizza - 250 Tk");
        cbPizza.setBounds(220, 170, 200, 30);
        cbPizza.setFont(f2);
        panel.add(cbPizza);

        cbBurger = new JCheckBox("Burger - 150 Tk");
        cbBurger.setBounds(220, 210, 200, 30);
        cbBurger.setFont(f2);
        panel.add(cbBurger);

        cbCoffee = new JCheckBox("Coffee - 120 Tk");
        cbCoffee.setBounds(220, 250, 200, 30);
        cbCoffee.setFont(f2);
        panel.add(cbCoffee);

        cbJuice = new JCheckBox("Juice - 100 Tk");
        cbJuice.setBounds(220, 290, 200, 30);
        cbJuice.setFont(f2);
        panel.add(cbJuice);

        
        billArea = new JTextArea();
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        billArea.setEditable(false);

        scroll = new JScrollPane(billArea);
        scroll.setBounds(100, 340, 500, 200); 
        panel.add(scroll);

       
        totalOrdersLabel = new JLabel("Total Orders: 0");
        totalOrdersLabel.setBounds(200, 550, 200, 30); 
        totalOrdersLabel.setFont(f2);
        panel.add(totalOrdersLabel);

        totalBillLabel = new JLabel("Total Bill: 0 Tk");
        totalBillLabel.setBounds(400, 550, 200, 30); 
        totalBillLabel.setFont(f2);
        panel.add(totalBillLabel);

        
        btnShowOrder = new JButton("Show Order");
        btnShowOrder.setBounds(80, 600, 150, 40);
        btnShowOrder.setFont(f2);
        btnShowOrder.addActionListener(this);
        panel.add(btnShowOrder);

        btnConfirm = new JButton("Confirm Order");
        btnConfirm.setBounds(240, 600, 150, 40);
        btnConfirm.setFont(f2);
        btnConfirm.addActionListener(this);
        panel.add(btnConfirm);

        btnClear = new JButton("Clear");
        btnClear.setBounds(400, 600, 120, 40);
        btnClear.setFont(f2);
        btnClear.addActionListener(this);
        panel.add(btnClear);

        btnExit = new JButton("Exit");
        btnExit.setBounds(530, 600, 120, 40);
        btnExit.setFont(f2);
        btnExit.addActionListener(this);
        panel.add(btnExit);

        super.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == btnShowOrder) {
            String currentSelection = "";

            if(cbPizza.isSelected()) {
                currentSelection += "Pizza - 250 Tk\n";
            }
            if(cbBurger.isSelected()) {
                currentSelection += "Burger - 150 Tk\n";
            }
            if(cbCoffee.isSelected()) {
                currentSelection += "Coffee - 120 Tk\n";
            }
            if(cbJuice.isSelected()) {
                currentSelection += "Juice - 100 Tk\n";
            }

            if(currentSelection.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No items selected to show!");
                billArea.setText("");
            } else {
                billArea.setText("--- Current Selection ---\n");
                billArea.append(currentSelection);
            }
        }
        
        
        else if(ae.getSource() == btnConfirm) {
            
            
            String date = dateField.getText().trim();
            String customerId = customerIdField.getText().trim();
            
            
            if (date.isEmpty() || customerId.isEmpty()) {
                 JOptionPane.showMessageDialog(this, "Please enter both Date and Customer ID before confirming the order!");
                 return; 
            }

            int bill = 0;
            String orderList = "";

            if(cbPizza.isSelected()) {
                bill += 250;
                orderList += "Pizza - 250 Tk\n";
            }
            if(cbBurger.isSelected()) {
                bill += 150;
                orderList += "Burger - 150 Tk\n";
            }
            if(cbCoffee.isSelected()) {
                bill += 120;
                orderList += "Coffee - 120 Tk\n";
            }
            if(cbJuice.isSelected()) {
                bill += 100;
                orderList += "Juice - 100 Tk\n";
            }

            if(orderList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No item selected to confirm!");
            } else {
                totalOrders++;
                totalBill += bill;

                
                Order obj = new Order(date, customerId, orderList, bill);
                orderStack.push(obj);

               
                obj.saveBill(); 

               
                billArea.setText("-----------------------------\n");
              
                billArea.append("Date: " + date + "\n");
                billArea.append("Customer ID: " + customerId + "\n");
                billArea.append("-----------------------------\n");

                int count = 1;
                for(Order o : orderStack) {
                    billArea.append("Order #" + count + ":\n");
                    billArea.append(o.getDetails());
                    billArea.append("Bill: " + o.getBill() + " Tk\n");
                    billArea.append("-----------------------------\n");
                    count++;
                }

                totalOrdersLabel.setText("Total Orders: " + totalOrders);
                totalBillLabel.setText("Total Bill: " + totalBill + " Tk");
                
               
                cbPizza.setSelected(false);
                cbBurger.setSelected(false);
                cbCoffee.setSelected(false);
                cbJuice.setSelected(false);
            }
        }
        

        else if(ae.getSource() == btnClear) {
            billArea.setText("");
            cbPizza.setSelected(false);
            cbBurger.setSelected(false);
            cbCoffee.setSelected(false);
            cbJuice.setSelected(false);
            
            
            dateField.setText("");
            customerIdField.setText("");
            
            totalOrders = 0;
            totalBill = 0;
            orderStack.clear();
            totalOrdersLabel.setText("Total Orders: 0");
            totalBillLabel.setText("Total Bill: 0 Tk");
        }
        else if(ae.getSource() == btnExit) {
            System.exit(0);
        }
    }
}
package Entity;
import java.lang.*;
import java.io.*;
import javax.swing.*;

public class Order {
    private String date; 
    private String customerId; 
    private String details;
    private int bill;

    private File file;
    private FileWriter fwriter;

    public Order() { }

    
    public Order(String date, String customerId, String details, int bill) {
        this.date = date;
        this.customerId = customerId;
        this.details = details;
        this.bill = bill;
    }

    
    public Order(String details, int bill) {
        this.details = details;
        this.bill = bill;
        this.date = "N/A"; 
        this.customerId = "N/A"; 
    }

    public String getDetails() { return details; }
    public int getBill() { return bill; }

    public void saveBill() {
        try {
            file = new File("./Data/orders.txt");
            if(!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            fwriter = new FileWriter(file, true);
            fwriter.write("===============================\n");
            
            fwriter.write("Date: " + date + "\n");
            fwriter.write("Customer ID: " + customerId + "\n");
            fwriter.write("-------------------------------\n");
            fwriter.write(details);
            fwriter.write("Total Bill: " + bill + " Tk\n");
            fwriter.write("===============================\n");
            fwriter.flush();
            fwriter.close();
        }
        catch(IOException ioe) {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving bill!");
        }
    }
}
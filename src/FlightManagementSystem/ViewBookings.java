package FlightManagementSystem;

import static FlightManagementSystem.Login.user_access;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ViewBookings extends JFrame implements ActionListener{
    
    private DefaultTableModel tableModel;
    private JTable flightTable;
    private JButton button1;
    
    ViewBookings() {
        setTitle("Ticket Details");
        setSize(750, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        button1 = new JButton("BACK");
        button1.addActionListener(this);
        
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Name");
        tableModel.addColumn("Identity ID");
        tableModel.addColumn("User ID");
        tableModel.addColumn("Gender");
        tableModel.addColumn("Flight Number");
        tableModel.addColumn("Source");
        tableModel.addColumn("Destination");
        tableModel.addColumn("Departure Time");
        tableModel.addColumn("Arrival Time");
        tableModel.addColumn("Amount Paid");
        flightTable = new JTable(tableModel);
        
        JScrollPane scrollPane = new JScrollPane(flightTable);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(button1);
        add(bottomPanel, BorderLayout.SOUTH);
        
        loadTicketDetails();
    }
    
        public void actionPerformed(ActionEvent e){
                if(e.getSource() == button1){
                    new Dashboard().setVisible(true);
                    dispose();
                }
            }
    
    private void loadTicketDetails() {
        tableModel.setRowCount(0);
        
        JSONParser jsonparser = new JSONParser();
        boolean flag = false;
        
        try {
            JSONArray Flights = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/flight_data.json"));
            JSONArray Users = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/user_data.json"));
            
            if (Flights != null && !Flights.isEmpty() && Users != null && !Users.isEmpty()) {
                for (int i = 0; i < Users.toArray().length; i++) {
                    JSONObject user = (JSONObject) Users.get(i);
                    if (user.get("Flight Booked") != null) {
                        for (int j = 0; j < Flights.toArray().length; j++) {
                            JSONObject flight = (JSONObject) Flights.get(j);
                            if (flight.get("Flight Number").equals(user.get("Flight Booked"))) {
                                flag = true;
                                tableModel.addRow(new Object[]{
                                    user.get("Name"), user.get("Identity ID"), user.get("User ID"), user.get("Gender"),
                                    flight.get("Flight Number"), flight.get("Source"), flight.get("Destination"),
                                    flight.get("Departure Time"), flight.get("Arrival Time"), flight.get("Fare")
                                });
                                
                            }
                        }
                         flag = false;
                    }
                }
               
            }
            
            if(flag = false){
                JOptionPane.showMessageDialog(null, "You have not booked any Flight!!");
            }
            
        } catch (IOException | ParseException e) {
            e.printStackTrace();
        }

    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ViewBookings().setVisible(true);
            }
        });
    }
}

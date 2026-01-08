
package FlightManagementSystem;

import static FlightManagementSystem.Login.user_access;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.TableCellRenderer;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class FlightSearchApp extends JFrame implements ActionListener {
    private DefaultTableModel tableModel;
    private JTable flightTable;
    
    private JButton button1;

    public FlightSearchApp() {
        
        setTitle("List Of Flights");
        setSize(750, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        button1 = new JButton("BACK");
        button1.addActionListener(this);

        JPanel searchPanel = new JPanel();
        JLabel sourceLabel = new JLabel("Source:");
        JTextField sourceField = new JTextField(20);
        JLabel destinationLabel = new JLabel("Destination:");
        JTextField destinationField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String source = sourceField.getText().trim();
          String destination = destinationField.getText().trim();
                
               searchFlights(source,destination);
            }
        });

        searchPanel.add(sourceLabel);
        searchPanel.add(sourceField);
        searchPanel.add(destinationLabel);
        searchPanel.add(destinationField);
        searchPanel.add(searchButton);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Flight Number");
        tableModel.addColumn("Source");
        tableModel.addColumn("Destination");
        tableModel.addColumn("Departure Time");
        tableModel.addColumn("Arrival Time");
        tableModel.addColumn("Fare");
        tableModel.addColumn("Seats Available");
        tableModel.addColumn("Book Now");
        flightTable = new JTable(tableModel);
        
        flightTable.getColumn("Book Now").setCellRenderer((TableCellRenderer) new ButtonRenderer());
        flightTable.getColumn("Book Now").setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(flightTable);

        setLayout(new BorderLayout());
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(button1);
        add(bottomPanel, BorderLayout.SOUTH);
        
    }
    
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == button1){
            new User_Dashboard().setVisible(true);
            dispose();
    }
    }
    
    private void searchFlights(String source, String destination) {
        tableModel.setRowCount(0); 
        
                JSONParser jsonparser = new JSONParser();
        
        try{
            JSONArray Flights = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/flight_data.json"));
            
            for(int i=0; i<Flights.toArray().length; i++){
                JSONObject flight = (JSONObject) Flights.get(i);
                if(source.equals(flight.get("Source")) && destination.equals(flight.get("Destination"))){
                    tableModel.addRow(new Object[]{flight.get("Flight Number"), flight.get("Source"), flight.get("Destination"), flight.get("Departure Time"), flight.get("Arrival Time"),flight.get("Fare"),flight.get("Seats Available")});
                }
            }
        }
        catch(IOException | ParseException e){
            
        }
    }
    


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FlightSearchApp().setVisible(true);
            }
        });
    }
    
    class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }

    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        
        if (isSelected) {
            setForeground(table.getSelectionForeground());
            setBackground(table.getSelectionBackground());
        } else {
            setForeground(table.getForeground());
            setBackground(UIManager.getColor("Button.background"));
        }
        setText((value == null) ? "" : value.toString());
        return this;
        
           
    }
}

class ButtonEditor extends DefaultCellEditor {
    protected JButton button;

    private String label;

    private boolean isPushed;

    public ButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        button = new JButton();
        button.setOpaque(true);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fireEditingStopped();
            }
        });
    }

    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        if (isSelected) {
            button.setForeground(table.getSelectionForeground());
            button.setBackground(table.getSelectionBackground());
        } else {
            button.setForeground(table.getForeground());
            button.setBackground(table.getBackground());
        }
        label = (value == null) ? "" : value.toString();
        button.setText(label);
        isPushed = true;
        return button;
    }

    public Object getCellEditorValue() {
        
        String flightBooked = "";

        if (isPushed) {
            
            flightBooked = tableModel.getValueAt(flightTable.getSelectedRow(), 0).toString();
            
            JOptionPane.showMessageDialog(null, "Booking Successful");
            
            
            JSONParser jsonparser = new JSONParser();
            
            try{
                JSONArray Flights = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/flight_data.json"));
                
                for(int i=0; i<Flights.toArray().length; i++){
                    JSONObject flight = (JSONObject) Flights.get(i);
                    if(flightBooked.equals(flight.get("Flight Number"))){
                      long seats =  (long)((JSONObject)Flights.get(i)).get("Seats Available");
                       ((JSONObject)Flights.get(i)).put("Seats Available", seats - 1);
             
                    try{
         
                FileWriter fw = new FileWriter("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/flight_data.json");
                fw.write(Flights.toJSONString());
                fw.flush();
                         
            }
            catch(IOException r){
                
            }

                }
           }
        }
            
           catch(IOException | ParseException ex){
                
            }
            
            
             try{
                JSONArray Flights = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/flight_data.json"));
                JSONArray Users = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/user_data.json"));
                
                
                for(int j=0; j<Flights.toArray().length; j++){
                    JSONObject flight = (JSONObject) Flights.get(j);
                    
                    if(flightBooked.equals(flight.get("Flight Number"))){
                      
                       ((JSONObject)Users.get(user_access)).put("isBooked",true);
                       ((JSONObject)Users.get(user_access)).put("Flight Booked", flightBooked);
             
                    try{
         
                FileWriter f = new FileWriter("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/user_data.json");
                f.write(Users.toJSONString());
                f.flush();
                         
            }
            catch(IOException r){
                
            }

                }
           }
        }
           catch(IOException | ParseException ex){
                
            }
            
            
             
    new Confirmation_page().setVisible(true);
    isPushed = false;
    
        }        
        return label;
}
    

    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}
}




import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TicketConfirmationPage extends JFrame {
    private JLabel sourceLabel, destinationLabel, dateLabel, classLabel;
    private JTextField sourceField, destinationField, dateField, classField;
    private JButton confirmButton;

    public TicketConfirmationPage() {
        setTitle("Ticket Confirmation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        sourceLabel = new JLabel("Source:");
        destinationLabel = new JLabel("Destination:");
        dateLabel = new JLabel("Date of Departure:");
        classLabel = new JLabel("Class:");

        sourceField = new JTextField(20);
        destinationField = new JTextField(20);
        dateField = new JTextField(20);
        classField = new JTextField(20);

        confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String source = sourceField.getText();
                String destination = destinationField.getText();
                String date = dateField.getText();
                String ticketClass = classField.getText();

                // Here you can do whatever you want with the ticket details
                Ticket ticket = new Ticket(source, destination, date, ticketClass);
                // For example, you can display a confirmation message
                JOptionPane.showMessageDialog(null, "Ticket Confirmed:\n" + ticket.toString());
            }
        });

        JPanel panel = new JPanel(new GridLayout(5, 2));
        panel.add(sourceLabel);
        panel.add(sourceField);
        panel.add(destinationLabel);
        panel.add(destinationField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(classLabel);
        panel.add(classField);
        panel.add(confirmButton);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TicketConfirmationPage();
            }
        });
    }
}

class Ticket {
    private String source;
    private String destination;
    private String date;
    private String ticketClass;

    public Ticket(String source, String destination, String date, String ticketClass) {
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.ticketClass = ticketClass;
    }

    @Override
    public String toString() {
        return "Source: " + source + "\nDestination: " + destination + "\nDate: " + date + "\nClass: " + ticketClass;
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MovieTicketApp extends JFrame {

    // Movies and prices
    String[] movies = {
            "Reality",
            "King",
            "Avengers: Doomsday",
            "Eetha",
            "Irandu Vaanam"
    };

    double[] prices = {
            200,
            180,
            250,
            220,
            200
    };

    String[] showTimes = {
            "10:00 AM",
            "1:00 PM",
            "4:00 PM",
            "7:00 PM",
            "10:00 PM"
    };

    // Seat information
    JButton[] seatButtons = new JButton[30];
    boolean[] bookedSeats = new boolean[30];

    ArrayList<Integer> selectedSeats = new ArrayList<>();

    JComboBox<String> movieBox;
    JComboBox<String> showBox;
    JTextField nameField;
    JLabel totalLabel;

    double totalAmount = 0;

    public MovieTicketApp() {

        setTitle("Movie Ticket Booking System");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createUI();

        setVisible(true);
    }

    // ================= CREATE USER INTERFACE =================

    void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ================= TITLE =================

        JLabel title = new JLabel(
                "MOVIE TICKET BOOKING SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));

        mainPanel.add(title, BorderLayout.NORTH);

        // ================= MOVIE DETAILS =================

        JPanel detailsPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        detailsPanel.setBorder(
                BorderFactory.createTitledBorder("Booking Details")
        );

        JLabel nameLabel = new JLabel("Customer Name:");

        nameField = new JTextField();

        JLabel movieLabel = new JLabel("Select Movie:");

        movieBox = new JComboBox<>(movies);

        JLabel showLabel = new JLabel("Select Show:");

        showBox = new JComboBox<>(showTimes);

        detailsPanel.add(nameLabel);
        detailsPanel.add(nameField);

        detailsPanel.add(movieLabel);
        detailsPanel.add(movieBox);

        detailsPanel.add(showLabel);
        detailsPanel.add(showBox);

        mainPanel.add(detailsPanel, BorderLayout.WEST);

        // ================= SEAT PANEL =================

        JPanel seatPanel = new JPanel(new GridLayout(6, 5, 10, 10));

        seatPanel.setBorder(
                BorderFactory.createTitledBorder("Select Seats")
        );

        for (int i = 0; i < 30; i++) {

            final int seatNumber = i;

            seatButtons[i] = new JButton("S" + (i + 1));

            seatButtons[i].setFont(
                    new Font("Arial", Font.BOLD, 14)
            );

            seatButtons[i].setBackground(Color.GREEN);

            seatButtons[i].setFocusPainted(false);

            seatButtons[i].addActionListener(e ->
                    selectSeat(seatNumber)
            );

            seatPanel.add(seatButtons[i]);
        }

        mainPanel.add(seatPanel, BorderLayout.CENTER);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(new BorderLayout());

        totalLabel = new JLabel("Total: ₹0.00");

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        bottomPanel.add(totalLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel();

        JButton bookButton = new JButton("BOOK TICKET");

        JButton clearButton = new JButton("CLEAR");

        JButton exitButton = new JButton("EXIT");

        bookButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        clearButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        exitButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        buttonPanel.add(bookButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // ================= BUTTON ACTIONS =================

        bookButton.addActionListener(e -> bookTicket());

        clearButton.addActionListener(e -> clearSelection());

        exitButton.addActionListener(e -> System.exit(0));

        add(mainPanel);
    }

    // ================= SELECT SEAT =================

    void selectSeat(int seatNumber) {

        if (bookedSeats[seatNumber]) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seat " + (seatNumber + 1) +
                            " is already booked!",
                    "Seat Unavailable",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (selectedSeats.contains(seatNumber)) {

            selectedSeats.remove(
                    Integer.valueOf(seatNumber)
            );

            seatButtons[seatNumber].setBackground(Color.GREEN);

        } else {

            selectedSeats.add(seatNumber);

            seatButtons[seatNumber].setBackground(Color.YELLOW);
        }

        calculateTotal();
    }

    // ================= CALCULATE TOTAL =================

    void calculateTotal() {

        int movieIndex = movieBox.getSelectedIndex();

        double price = prices[movieIndex];

        totalAmount = selectedSeats.size() * price;

        totalLabel.setText(
                String.format(
                        "Total: ₹%.2f",
                        totalAmount
                )
        );
    }

    // ================= BOOK TICKET =================

    void bookTicket() {

        String customerName =
                nameField.getText().trim();

        if (customerName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer name!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (selectedSeats.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select at least one seat!",
                    "No Seat Selected",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        showPaymentScreen();
    }

    // ================= PAYMENT SCREEN =================

    void showPaymentScreen() {

        JDialog paymentDialog =
                new JDialog(
                        this,
                        "Payment",
                        true
                );

        paymentDialog.setSize(450, 400);

        paymentDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(
                new GridLayout(6, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        JLabel heading =
                new JLabel(
                        "PAYMENT",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        JLabel amountLabel =
                new JLabel(
                        String.format(
                                "Amount to Pay: ₹%.2f",
                                totalAmount
                        ),
                        SwingConstants.CENTER
                );

        amountLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        JLabel paymentLabel =
                new JLabel("Select Payment Method:");

        String[] paymentMethods = {
                "UPI",
                "Credit Card",
                "Debit Card",
                "Cash"
        };

        JComboBox<String> paymentBox =
                new JComboBox<>(paymentMethods);

        JButton payButton =
                new JButton("PAY NOW");

        JButton cancelButton =
                new JButton("CANCEL");

        panel.add(heading);
        panel.add(amountLabel);
        panel.add(paymentLabel);
        panel.add(paymentBox);
        panel.add(payButton);
        panel.add(cancelButton);

        paymentDialog.add(panel);

        payButton.addActionListener(e -> {

            String method =
                    (String) paymentBox.getSelectedItem();

            for (int seat : selectedSeats) {
                bookedSeats[seat] = true;

                seatButtons[seat].setBackground(Color.RED);
            }

            paymentDialog.dispose();

            showBill(method);
        });

        cancelButton.addActionListener(e ->
                paymentDialog.dispose()
        );

        paymentDialog.setVisible(true);
    }

    // ================= BILL =================

    void showBill(String paymentMethod) {

        StringBuilder bill =
                new StringBuilder();

        String customer =
                nameField.getText();

        String movie =
                (String) movieBox.getSelectedItem();

        String show =
                (String) showBox.getSelectedItem();

        bill.append(
                "================================\n"
        );

        bill.append(
                "       MOVIE TICKET RECEIPT       \n"
        );

        bill.append(
                "================================\n\n"
        );

        bill.append(
                "Customer Name : "
        ).append(customer).append("\n");

        bill.append(
                "Movie         : "
        ).append(movie).append("\n");

        bill.append(
                "Show Time     : "
        ).append(show).append("\n");

        bill.append(
                "Seats         : "
        );

        for (int i = 0; i < selectedSeats.size(); i++) {

            bill.append(
                    "S" +
                    (selectedSeats.get(i) + 1)
            );

            if (i < selectedSeats.size() - 1) {
                bill.append(", ");
            }
        }

        bill.append("\n");

        bill.append(
                "Tickets       : "
        ).append(selectedSeats.size()).append("\n");

        bill.append(
                "Payment       : "
        ).append(paymentMethod).append("\n");

        bill.append(
                "--------------------------------\n"
        );

        bill.append(
                String.format(
                        "Total Amount  : ₹%.2f\n",
                        totalAmount
                )
        );

        bill.append(
                "================================\n"
        );

        bill.append(
                "       BOOKING SUCCESSFUL!       \n"
        );

        bill.append(
                "================================"
        );

        JTextArea billArea =
                new JTextArea(
                        bill.toString()
                );

        billArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        15
                )
        );

        billArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(billArea);

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Booking Receipt",
                JOptionPane.INFORMATION_MESSAGE
        );

        selectedSeats.clear();

        totalAmount = 0;

        totalLabel.setText("Total: ₹0.00");

        nameField.setText("");
    }

    // ================= CLEAR SELECTION =================

    void clearSelection() {

        for (int seat : selectedSeats) {

            seatButtons[seat].setBackground(
                    Color.GREEN
            );
        }

        selectedSeats.clear();

        totalAmount = 0;

        totalLabel.setText("Total: ₹0.00");
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new MovieTicketApp()
        );
    }
}
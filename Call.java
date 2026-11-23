
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class Call extends JFrame implements ActionListener {

    private JButton selectNetworkBtn, startCallBtn, endCallBtn, resetBtn;
    private JLabel timeLabel, durationLabel, statusLabel, chargesLabel;
    private JTextField phoneNumberField;
    private JTable historyTable;
    private DefaultTableModel tableModel;

    private javax.swing.Timer clockTimer, durationTimer;

    private int durationSeconds = 0;
    private boolean networkSelected = false;
    private boolean isOtherNetwork = false;
    private String currentNetwork = "";
    private LocalDateTime callStartTime;

    private List<CallRecord> callHistory = new ArrayList<>();

    public Call() {
        setTitle("Almond's Mobile Billing System - Improved");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(550, 650));
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));
        add(mainPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        timeLabel = new JLabel("Time: --:--:--", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        timeLabel.setForeground(new Color(44, 62, 80));
        gbc.gridy = 0;
        mainPanel.add(timeLabel, gbc);

        durationLabel = new JLabel("Duration: 00:00", SwingConstants.CENTER);
        durationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        gbc.gridy = 1;
        mainPanel.add(durationLabel, gbc);

        statusLabel = new JLabel("Status: Please select a network", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        statusLabel.setForeground(new Color(127, 140, 141));
        gbc.gridy = 2;
        mainPanel.add(statusLabel, gbc);

        JPanel dialPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        dialPanel.setOpaque(false);
        dialPanel.add(new JLabel("Phone Number:"));
        phoneNumberField = new JTextField(15);
        dialPanel.add(phoneNumberField);
        gbc.gridy = 3;
        mainPanel.add(dialPanel, gbc);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 8, 0));
        buttonPanel.setOpaque(false);

        selectNetworkBtn = createStyledButton("Select Network", new Color(52, 152, 219));
        startCallBtn = createStyledButton("Start Call", new Color(46, 204, 113));
        endCallBtn = createStyledButton("End Call", new Color(231, 76, 60));
        resetBtn = createStyledButton("Reset All", new Color(149, 165, 166));

        startCallBtn.setEnabled(false);
        endCallBtn.setEnabled(false);

        buttonPanel.add(selectNetworkBtn);
        buttonPanel.add(startCallBtn);
        buttonPanel.add(endCallBtn);
        buttonPanel.add(resetBtn);

        gbc.gridy = 4;
        mainPanel.add(buttonPanel, gbc);

        chargesLabel = new JLabel("Charges: KSH 0.00", SwingConstants.CENTER);
        chargesLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        chargesLabel.setForeground(new Color(41, 128, 185));
        gbc.gridy = 5;
        mainPanel.add(chargesLabel, gbc);

        String[] columns = {
            "Start Time", "Duration", "Network", "Number", "Charges (KSH)"
        };

        tableModel = new DefaultTableModel(columns, 0);
        historyTable = new JTable(tableModel);
        historyTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(historyTable);
        gbc.gridy = 6;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(scrollPane, gbc);

        initClock();
        setVisible(true);
    }

    private JButton createStyledButton(String text, Color baseColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(baseColor);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.addActionListener(this);
        return btn;
    }

    private void initClock() {
        clockTimer = new javax.swing.Timer(1000, e -> {
            LocalTime now = LocalTime.now();
            timeLabel.setText("Time: " +
                now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        });

        clockTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == selectNetworkBtn) {
            handleNetworkSelection();
        } else if (e.getSource() == startCallBtn) {
            handleStartCall();
        } else if (e.getSource() == endCallBtn) {
            handleEndCall();
        } else if (e.getSource() == resetBtn) {
            resetAll();
        }
    }

    private boolean isValidKenyanPhoneNumber(String number) {
        if (number == null || number.isEmpty()) {
            return false;
        }

        if (number.startsWith("0")) {
            if (number.length() == 10 &&
                number.matches("^0[17][0-9]{8}$")) {
                return true;
            }
        } else if (number.startsWith("+254")) {
            if (number.length() == 13 &&
                number.matches("^\\+254[17][0-9]{8}$")) {
                return true;
            }
        }

        return false;
    }

    private void handleNetworkSelection() {
        String[] options = {
            "Same Network (On-net)",
            "Other Network (Off-net)"
        };

        String choice = (String) JOptionPane.showInputDialog(
            this,
            "Choose call type:",
            "Network Selection",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice != null) {
            currentNetwork = choice;
            isOtherNetwork = choice.contains("Other");
            networkSelected = true;

            statusLabel.setText("Status: " + currentNetwork + " selected");
            statusLabel.setForeground(new Color(39, 174, 96));

            startCallBtn.setEnabled(true);
            selectNetworkBtn.setEnabled(false);
        }
    }

    private void handleStartCall() {
        String number = phoneNumberField.getText().trim();

        if (!isValidKenyanPhoneNumber(number)) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Kenyan phone number.\n\nAccepted formats:\n" +
                "- 0712345678 (10 digits starting with 0)\n" +
                "- +254712345678 (country code +254)",
                "Invalid Phone Number",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        callStartTime = LocalDateTime.now();
        durationSeconds = 0;

        startCallBtn.setEnabled(false);
        endCallBtn.setEnabled(true);

        statusLabel.setText("Status: CALL IN PROGRESS...");
        statusLabel.setForeground(new Color(230, 126, 34));

        durationTimer = new javax.swing.Timer(1000, ev -> {
            durationSeconds++;

            int mins = durationSeconds / 60;
            int secs = durationSeconds % 60;

            durationLabel.setText(
                String.format("Duration: %02d:%02d", mins, secs)
            );
        });

        durationTimer.start();
    }

    private void handleEndCall() {
        if (durationTimer != null) {
            durationTimer.stop();
        }

        endCallBtn.setEnabled(false);
        selectNetworkBtn.setEnabled(true);

        double totalCharges = calculateCharges();

        CallRecord record = new CallRecord(
            callStartTime,
            durationSeconds,
            currentNetwork,
            totalCharges,
            phoneNumberField.getText().trim()
        );

        callHistory.add(record);
        addToHistoryTable(record);

        chargesLabel.setText(
            String.format("Charges: KSH %.2f", totalCharges)
        );

        statusLabel.setText(
            "Status: Call ended - KSH " +
            String.format("%.2f", totalCharges)
        );

        statusLabel.setForeground(new Color(127, 140, 141));

        System.out.println(
            "=== Call Ended | Charges: KSH " + totalCharges +
            " | Duration: " + durationSeconds + "s ==="
        );

        resetForNewCall();
    }

    private double calculateCharges() {
        if (durationSeconds <= 0) {
            return 0.0;
        }

        int durationMinutes = (durationSeconds + 59) / 60;

        LocalTime now = LocalTime.now();
        int currentTime = now.getHour() * 100 + now.getMinute();

        double rate;

        if (isOtherNetwork) {
            rate = 5.00;
        } else {
            if (currentTime >= 600 && currentTime <= 1800) {
                rate = 4.00;
            } else {
                rate = 3.00;
            }
        }

        return rate * durationMinutes;
    }

    private void addToHistoryTable(CallRecord record) {
        tableModel.addRow(new Object[] {
            record.getFormattedStart(),
            record.getFormattedDuration(),
            record.getNetworkType(),
            record.getPhoneNumber(),
            String.format("%.2f", record.getCharges())
        });
    }

    private void resetForNewCall() {
        durationSeconds = 0;
        durationLabel.setText("Duration: 00:00");
        phoneNumberField.setText("");

        startCallBtn.setEnabled(false);
        endCallBtn.setEnabled(false);
    }

    private void resetAll() {
        if (durationTimer != null) {
            durationTimer.stop();
        }

        resetForNewCall();

        callHistory.clear();
        tableModel.setRowCount(0);

        chargesLabel.setText("Charges: KSH 0.00");
        statusLabel.setText("Status: Please select a network");
        statusLabel.setForeground(new Color(127, 140, 141));

        selectNetworkBtn.setEnabled(true);
        networkSelected = false;
    }

    private static class CallRecord {
        private final LocalDateTime startTime;
        private final int durationSeconds;
        private final String networkType;
        private final double charges;
        private final String phoneNumber;

        public CallRecord(
            LocalDateTime start,
            int dur,
            String net,
            double chg,
            String num
        ) {
            this.startTime = start;
            this.durationSeconds = dur;
            this.networkType = net;
            this.charges = chg;
            this.phoneNumber = num;
        }

        public String getFormattedStart() {
            return startTime.format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );
        }

        public String getFormattedDuration() {
            int min = durationSeconds / 60;
            int sec = durationSeconds % 60;

            return String.format("%02d:%02d", min, sec);
        }

        public String getNetworkType() {
            return networkType;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public double getCharges() {
            return charges;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(Call::new);
    }
}

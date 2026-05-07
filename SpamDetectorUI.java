import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

// EmailAlert class
class EmailAlert {
    String emailId;
    String alertType;
    String content;
    String timestamp;

    EmailAlert(String emailId, String alertType, String content, String timestamp) {
        this.emailId = emailId;
        this.alertType = alertType;
        this.content = content;
        this.timestamp = timestamp;
    }
}

public class SpamDetectorUI extends JFrame {

    JTextField emailField, timeField;
    JTextArea messageArea, outputArea;
    JButton detectBtn, clearBtn, displayBtn, sortTypeBtn;

    ArrayList<EmailAlert> alerts = new ArrayList<>();

    public SpamDetectorUI() {

        setTitle("📧 Email Spam Detector");
        setSize(700, 550);
        setLayout(new BorderLayout(10, 10));

        Font f = new Font("Arial", Font.PLAIN, 18);
        Font bf = new Font("Arial", Font.BOLD, 18);

        // Top Panel
        JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        topPanel.add(new JLabel("Email ID:"));
        emailField = new JTextField();
        emailField.setFont(f);
        topPanel.add(emailField);

        topPanel.add(new JLabel("Message (TYPE: message):"));
        messageArea = new JTextArea(3, 20);
        messageArea.setFont(f);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        topPanel.add(new JScrollPane(messageArea));

        topPanel.add(new JLabel("Timestamp:"));
        timeField = new JTextField();
        timeField.setFont(f);
        topPanel.add(timeField);

        add(topPanel, BorderLayout.NORTH);

        // Buttons (FIXED SIZE using FlowLayout)
        detectBtn = new JButton("Detect (SPAM)");
        clearBtn = new JButton("Clear");
        displayBtn = new JButton("Sort by Time");
        sortTypeBtn = new JButton("Sort by Alert Type");

        detectBtn.setFont(bf);
        clearBtn.setFont(bf);
        displayBtn.setFont(bf);
        sortTypeBtn.setFont(bf);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.add(detectBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(displayBtn);
        buttonPanel.add(sortTypeBtn);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setFont(f);
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(buttonPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Actions
        detectBtn.addActionListener(e -> detectSpam());

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        displayBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayAllSortedByTime();
            }
        });

        sortTypeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayAllSortedByType();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void detectSpam() {
        try {
            String email = emailField.getText().trim();
            String message = messageArea.getText().trim();
            String time = timeField.getText().trim();

            if (email.isEmpty() || message.isEmpty() || time.isEmpty())
                throw new Exception("⚠ Fill all fields");

            if (!message.contains(":"))
                throw new Exception("⚠ Use TYPE: message format");

            String type = message.substring(0, message.indexOf(":")).trim();

            EmailAlert alert = new EmailAlert(email, type, message, time);
            alerts.add(alert);

            StringBuffer sb = new StringBuffer();

            for (EmailAlert a : alerts) {
                if (a.alertType.equalsIgnoreCase("SPAM")) {
                    sb.append("📩 Email: ").append(a.emailId)
                      .append("\n⚠ Type: ").append(a.alertType)
                      .append("\n📝 Message: ").append(a.content)
                      .append("\n⏰ Time: ").append(a.timestamp)
                      .append("\n-----------------------------\n");
                }
            }

            outputArea.setText(sb.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    void displayAllSortedByTime() {
        Collections.sort(alerts, (a, b) -> a.timestamp.compareTo(b.timestamp));
        displayAll();
    }

    void displayAllSortedByType() {
        Collections.sort(alerts, (a, b) -> a.alertType.compareToIgnoreCase(b.alertType));
        displayAll();
    }

    void displayAll() {
        StringBuffer sb = new StringBuffer();

        for (EmailAlert a : alerts) {
            sb.append("📩 Email: ").append(a.emailId)
              .append("\n⚠ Type: ").append(a.alertType)
              .append("\n📝 Message: ").append(a.content)
              .append("\n⏰ Time: ").append(a.timestamp)
              .append("\n-----------------------------\n");
        }

        outputArea.setText(sb.toString());
    }

    void clearFields() {
        emailField.setText("");
        messageArea.setText("");
        timeField.setText("");
    }

    public static void main(String[] args) {
        new SpamDetectorUI();
    }
}

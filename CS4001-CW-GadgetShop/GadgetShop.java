import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.ArrayList;

public class GadgetShop implements ActionListener {
    private ArrayList<Gadget> gadgets = new ArrayList<>();

    private JFrame frame;
    private JTextField modelField, priceField, weightField, sizeField;
    private JTextField creditField, memoryField, phoneField, durationField;
    private JTextField downloadField, displayNumField;
    private JButton addMobileBtn, addMP3Btn, clearBtn, displayAllBtn, makeCallBtn, downloadBtn, clearInventoryBtn;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GadgetShop());
    }

    public GadgetShop() {
        frame = new JFrame("Gadget Shop Inventory System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // --- 1. Gadget Creation Panel ---
        JPanel creationPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        creationPanel.setBorder(BorderFactory.createTitledBorder("Add New Gadget"));
        
        modelField = new JTextField();
        priceField = new JTextField();
        weightField = new JTextField();
        sizeField = new JTextField();
        creditField = new JTextField();
        memoryField = new JTextField();

        creationPanel.add(new JLabel("Model:")); creationPanel.add(modelField);
        creationPanel.add(new JLabel("Price (£):")); creationPanel.add(priceField);
        creationPanel.add(new JLabel("Weight (g):")); creationPanel.add(weightField);
        creationPanel.add(new JLabel("Size (e.g., 71mm x 137mm x 9mm):")); creationPanel.add(sizeField);
        creationPanel.add(new JLabel("Initial Credit (Minutes) [Mobile]:")); creationPanel.add(creditField);
        creationPanel.add(new JLabel("Initial Memory (MB) [MP3]:")); creationPanel.add(memoryField);

        // --- 2. Gadget Operations Panel ---
        JPanel operationsPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        operationsPanel.setBorder(BorderFactory.createTitledBorder("Gadget Operations"));

        displayNumField = new JTextField();
        phoneField = new JTextField();
        durationField = new JTextField();
        downloadField = new JTextField();

        operationsPanel.add(new JLabel("Display Number (Index):")); operationsPanel.add(displayNumField);
        operationsPanel.add(new JLabel("Phone Number:")); operationsPanel.add(phoneField);
        operationsPanel.add(new JLabel("Duration (Minutes):")); operationsPanel.add(durationField);
        operationsPanel.add(new JLabel("Download Size (MB):")); operationsPanel.add(downloadField);

        // --- 3. Buttons Panel ---
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        addMobileBtn = new JButton("Add Mobile");
        addMP3Btn = new JButton("Add MP3");
        clearBtn = new JButton("Clear Fields");
        displayAllBtn = new JButton("Display All");
        makeCallBtn = new JButton("Make A Call");
        downloadBtn = new JButton("Download Music");
        clearInventoryBtn = new JButton("Clear Inventory"); // Additional Feature

        addMobileBtn.addActionListener(this);
        addMP3Btn.addActionListener(this);
        clearBtn.addActionListener(this);
        displayAllBtn.addActionListener(this);
        makeCallBtn.addActionListener(this);
        downloadBtn.addActionListener(this);
        clearInventoryBtn.addActionListener(this);

        buttonPanel.add(addMobileBtn);
        buttonPanel.add(addMP3Btn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(displayAllBtn);
        buttonPanel.add(makeCallBtn);
        buttonPanel.add(downloadBtn);
        buttonPanel.add(clearInventoryBtn);

        mainPanel.add(creationPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15))); 
        mainPanel.add(operationsPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15))); 
        mainPanel.add(buttonPanel);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }

    // --- Precise Input Reader Methods ---
    private String getModel() {
        String text = modelField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Model' field cannot be empty.");
        return text;
    }

    private double getPrice() {
        String text = priceField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Price' field cannot be empty.");
        try { return Double.parseDouble(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Price' field must be a valid number."); }
    }

    private int getWeight() {
        String text = weightField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Weight' field cannot be empty.");
        try { return Integer.parseInt(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Weight' field must be a whole number."); }
    }

    private String getSize() {
        String text = sizeField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Size' field cannot be empty.");
        return text;
    }

    private int getCredit() {
        String text = creditField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Initial Credit' field cannot be empty.");
        try { return Integer.parseInt(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Initial Credit' must be a whole number."); }
    }

    private int getMemory() {
        String text = memoryField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Initial Memory' field cannot be empty.");
        try { return Integer.parseInt(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Initial Memory' must be a whole number."); }
    }

    private String getPhoneNumber() {
        String text = phoneField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Phone Number' field cannot be empty.");
        return text;
    }

    private int getDuration() {
        String text = durationField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Duration' field cannot be empty.");
        try { return Integer.parseInt(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Duration' must be a whole number."); }
    }

    private int getDownloadSize() {
        String text = downloadField.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException("The 'Download Size' field cannot be empty.");
        try { return Integer.parseInt(text); } 
        catch (NumberFormatException e) { throw new IllegalArgumentException("The 'Download Size' must be a whole number."); }
    }

    // Special Display Number Method (Maintains original try/catch requirement)
    private int getDisplayNumber() {
        int displayNum = -1;
        try {
            displayNum = Integer.parseInt(displayNumField.getText());
            if (displayNum < 0 || displayNum >= gadgets.size()) {
                JOptionPane.showMessageDialog(frame, "Display number is out of range. Must be 0 to " + (gadgets.size() - 1), "Error", JOptionPane.ERROR_MESSAGE);
                displayNum = -1;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Display number must be an integer.", "Error", JOptionPane.ERROR_MESSAGE);
            displayNum = -1;
        }
        return displayNum;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == addMobileBtn) {
                Mobile newMobile = new Mobile(getModel(), getPrice(), getWeight(), getSize(), getCredit());
                gadgets.add(newMobile);
                JOptionPane.showMessageDialog(frame, "Mobile added successfully at index " + (gadgets.size() - 1));
                
            } else if (e.getSource() == addMP3Btn) {
                MP3 newMP3 = new MP3(getModel(), getPrice(), getWeight(), getSize(), getMemory());
                gadgets.add(newMP3);
                JOptionPane.showMessageDialog(frame, "MP3 added successfully at index " + (gadgets.size() - 1));
                
            } else if (e.getSource() == clearBtn) {
                modelField.setText(""); priceField.setText(""); weightField.setText(""); sizeField.setText("");
                creditField.setText(""); memoryField.setText(""); phoneField.setText("");
                durationField.setText(""); downloadField.setText(""); displayNumField.setText("");
                
            } else if (e.getSource() == clearInventoryBtn) {
                gadgets.clear();
                JOptionPane.showMessageDialog(frame, "All gadgets have been permanently deleted from inventory.", "Inventory Cleared", JOptionPane.WARNING_MESSAGE);
                
            } else if (e.getSource() == displayAllBtn) {
                for (int i = 0; i < gadgets.size(); i++) {
                    System.out.println("--- Gadget Display Number: " + i + " ---");
                    gadgets.get(i).display();
                }
                
            } else if (e.getSource() == makeCallBtn) {
                int index = getDisplayNumber();
                if (index != -1) {
                    Gadget gadget = gadgets.get(index);
                    if (gadget instanceof Mobile) {
                        Mobile mobile = (Mobile) gadget;
                        int oldCredit = mobile.getCallingCredit();
                        mobile.makeCall(getPhoneNumber(), getDuration());
                        
                        if (mobile.getCallingCredit() < oldCredit) {
                            JOptionPane.showMessageDialog(frame, "Call successful! Remaining credit: " + mobile.getCallingCredit() + " mins", "Success", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Insufficient credit to make the call.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Selected gadget is not a Mobile.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
            } else if (e.getSource() == downloadBtn) {
                int index = getDisplayNumber();
                if (index != -1) {
                    Gadget gadget = gadgets.get(index);
                    if (gadget instanceof MP3) {
                        MP3 mp3 = (MP3) gadget;
                        int oldMemory = mp3.getAvailableMemory();
                        mp3.downloadMusic(getDownloadSize());
                        
                        if (mp3.getAvailableMemory() < oldMemory) {
                            JOptionPane.showMessageDialog(frame, "Music downloaded! Remaining memory: " + mp3.getAvailableMemory() + "MB", "Success", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Not enough memory to download music.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Selected gadget is not an MP3.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        } catch (IllegalArgumentException ex) {
            // Catches any precise error thrown by our getter methods
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GadgetShop {
    private ArrayList<Gadget> gadgets = new ArrayList<>();

    private JTextField modelField = new JTextField(10);
    private JTextField priceField = new JTextField(10);
    private JTextField weightField = new JTextField(10);
    private JTextField sizeField = new JTextField(10);
    private JTextField creditField = new JTextField(10);
    private JTextField memoryField = new JTextField(10);
    private JTextField phoneField = new JTextField(10);
    private JTextField durationField = new JTextField(10);
    private JTextField downloadField = new JTextField(10);
    private JTextField displayField = new JTextField(10);

    public GadgetShop() {
        JFrame frame = new JFrame("Gadget Shop");
        frame.setLayout(new GridLayout(12,2));

        frame.add(new JLabel("Model")); frame.add(modelField);
        frame.add(new JLabel("Price")); frame.add(priceField);
        frame.add(new JLabel("Weight")); frame.add(weightField);
        frame.add(new JLabel("Size")); frame.add(sizeField);
        frame.add(new JLabel("Credit")); frame.add(creditField);
        frame.add(new JLabel("Memory")); frame.add(memoryField);
        frame.add(new JLabel("Phone")); frame.add(phoneField);
        frame.add(new JLabel("Duration")); frame.add(durationField);
        frame.add(new JLabel("Download Size")); frame.add(downloadField);
        frame.add(new JLabel("Display No")); frame.add(displayField);

        JButton addMobile = new JButton("Add Mobile");
        JButton addMP3 = new JButton("Add MP3");
        JButton displayAll = new JButton("Display All");
        JButton call = new JButton("Make Call");
        JButton download = new JButton("Download Music");
        JButton clear = new JButton("Clear");

        frame.add(addMobile); frame.add(addMP3);
        frame.add(displayAll); frame.add(call);
        frame.add(download); frame.add(clear);

        // BUTTON ACTIONS

        addMobile.addActionListener(e -> {
            try {
                Mobile m = new Mobile(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(weightField.getText()),
                    sizeField.getText(),
                    Integer.parseInt(creditField.getText())
                );
                gadgets.add(m);
                JOptionPane.showMessageDialog(frame, "Mobile Added!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        addMP3.addActionListener(e -> {
            try {
                MP3 mp = new MP3(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(weightField.getText()),
                    sizeField.getText(),
                    Integer.parseInt(memoryField.getText())
                );
                gadgets.add(mp);
                JOptionPane.showMessageDialog(frame, "MP3 Added!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        displayAll.addActionListener(e -> {
            for (int i = 0; i < gadgets.size(); i++) {
                System.out.println("Gadget Index: " + i);
                gadgets.get(i).display();
                System.out.println("------------");
            }
        });

        call.addActionListener(e -> {
            try {
                int index = Integer.parseInt(displayField.getText());
                Mobile m = (Mobile) gadgets.get(index);
                m.makeCall(phoneField.getText(), Integer.parseInt(durationField.getText()));
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error in making call!");
            }
        });

        download.addActionListener(e -> {
            try {
                int index = Integer.parseInt(displayField.getText());
                MP3 mp = (MP3) gadgets.get(index);
                mp.downloadMusic(Integer.parseInt(downloadField.getText()));
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error in download!");
            }
        });

        clear.addActionListener(e -> {
            JTextField[] fields = {modelField, priceField, weightField, sizeField,
                                  creditField, memoryField, phoneField,
                                  durationField, downloadField, displayField};
            for (JTextField f : fields) {
                f.setText("");
            }
        });

        frame.setSize(400,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new GadgetShop();
    }
}

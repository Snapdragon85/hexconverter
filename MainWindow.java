import javax.swing.*;
import java.awt.*;

public class MainWindow {
    
    private JFrame window;
    public String typeOfOperation = "null";

    public MainWindow() {


        window = new JFrame();
        window.setTitle("Hexadecimal Converter");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(500, 500);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        JPanel buttonPanel = new JPanel();
        JPanel convertPanel = new JPanel();
        JPanel userPanel = new JPanel();
        userPanel.setLayout(new GridBagLayout());
        buttonPanel.setLayout(new GridBagLayout());
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        convertPanel.setLayout(new GridBagLayout());
        

        JButton binary = new JButton("Binary");
        JButton decimal = new JButton("Decimal");
        JButton convert = new JButton("Convert");
        JTextField input = new JTextField(20);

        binary.addActionListener(e -> {
            typeOfOperation = "binary";
            System.out.println(typeOfOperation);
        });
            
        decimal.addActionListener(e -> {
            typeOfOperation = "decimal";
            System.out.println(typeOfOperation);
        });

        convert.addActionListener(e -> {
            System.out.println("Converting from " + typeOfOperation + "!");
            String userInput = input.getText();
            JOptionPane.showMessageDialog(window, "You Entered: " + userInput);
        });


        buttonPanel.add(binary);
        buttonPanel.add(decimal);
        convertPanel.add(convert);
        userPanel.add(input);
        mainPanel.add(userPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(convertPanel);
        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}

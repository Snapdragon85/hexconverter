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
        buttonPanel.setLayout(new GridBagLayout());
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));


        JButton binary = new JButton("Binary");
        JButton decimal = new JButton("Decimal");

        binary.addActionListener(e -> {
            typeOfOperation = "binary";
            System.out.println("Converting from Binary");
            System.out.println(typeOfOperation);
        });
            
        decimal.addActionListener(e -> {
            typeOfOperation = "decimal";
            System.out.println("Converting from demical");
            System.out.println(typeOfOperation);
        });


        buttonPanel.add(binary);
        buttonPanel.add(decimal);
        mainPanel.add(buttonPanel);
        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}

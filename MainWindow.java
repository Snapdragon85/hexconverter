import javax.swing.*;

public class MainWindow {
    
    private JFrame window;

    public MainWindow() {

        window = new JFrame();
        window.setTitle("Hexadecimal Converter");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(500, 500);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        JButton binary = new JButton("Binary");
        JButton decimal = new JButton("Decimal");
        JLabel title = new JLabel("Hexadecimal Converter");

        binary.addActionListener(e -> System.out.println("Converting from Binary!"));
        decimal.addActionListener(e -> System.out.println("Converting from Decimal!"));
    

        panel.add(binary);
        panel.add(decimal);
        panel.add(title);
        window.add(panel);
    }

    public void show() {
        window.setVisible(true);
    }
}

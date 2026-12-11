import javax.swing.*;

public class MainWindow {
    
    private JFrame window;

    public MainWindow() {
        window = new JFrame();
        window.setTitle("Hello World!");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setLocationRelativeTo(null);

        JButton button = new JButton("Click Me!");

        window.add(button);
        window.pack();
    }

    public void show() {
        window.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;


public class MainWindow {
    
    private JFrame window;
    public String typeOfOperation = "decimal";
    public String endingOperation = "decimal";

    public MainWindow() {


        window = new JFrame();
        window.setTitle("Hexadecimal Converter");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(500, 500);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

        ImageIcon image = new ImageIcon("logo.png");
        window.setIconImage(image.getImage());

        JPanel mainPanel = new JPanel();
        JPanel buttonPanel = new JPanel();
        JPanel buttonOutPanel = new JPanel();
        JPanel convertPanel = new JPanel();
        JPanel userPanel = new JPanel();
        JPanel heading = new JPanel();
        JPanel version = new JPanel();
        JPanel output = new JPanel();
        JPanel copy = new JPanel();

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        userPanel.setLayout(new GridBagLayout());
        buttonPanel.setLayout(new GridBagLayout());
        buttonOutPanel.setLayout(new GridBagLayout());
        convertPanel.setLayout(new GridBagLayout());
        heading.setLayout(new GridBagLayout());
        version.setLayout(new GridBagLayout());
        output.setLayout(new GridBagLayout());
        copy.setLayout(new GridBagLayout());
        

        JButton binary = new JButton("Binary");
        JButton decimal = new JButton("Decimal");
        JButton hexadecimal = new JButton("Hexadecimal");

        JButton binaryOut = new JButton("Binary");
        JButton decimalOut = new JButton("Decimal");
        JButton hexadecimalOut = new JButton("Hexadecimal");

        JButton convert = new JButton("Convert");
        JTextField input = new JTextField(20);

        JButton copyButton = new JButton("Copy");

        JLabel header = new JLabel("Hexadecimal Converter by SnapDragon85");
        JLabel versionText = new JLabel("version: beta");

        JLabel outputText = new JLabel("");

        binary.addActionListener(e -> {
            typeOfOperation = "binary";
            System.out.println(typeOfOperation);
        });
            
        decimal.addActionListener(e -> {
            typeOfOperation = "decimal";
            System.out.println(typeOfOperation);
        });

        hexadecimal.addActionListener(e -> {
            typeOfOperation = "hexadecimal";
            System.out.println(typeOfOperation);
        });


        binaryOut.addActionListener(e -> {
            endingOperation = "binary";
            System.out.println(endingOperation);
        });
            
        decimalOut.addActionListener(e -> {
            endingOperation = "decimal";
            System.out.println(endingOperation);
        });

        hexadecimalOut.addActionListener(e -> {
            endingOperation = "hexadecimal";
            System.out.println(endingOperation);
        });


        convert.addActionListener(e -> {
            String userInput = input.getText();
            System.out.println("Converting " + typeOfOperation + " to " + endingOperation + "!");
            //outputText.setText(userInput);
            if (typeOfOperation == "decimal" && endingOperation == "decimal") {
                outputText.setText(userInput);
            }
            if (typeOfOperation == "decimal" && endingOperation == "binary") {
                String binaryAnswer;
                int decimalInput = Integer.parseInt(userInput);
                binaryAnswer = Integer.toBinaryString(decimalInput);
                outputText.setText(binaryAnswer);
            } else if (typeOfOperation == "decimal" && endingOperation == "hexadecimal") {
                String hexAnswer;
                int decimalInput = Integer.parseInt(userInput);
                hexAnswer = Integer.toHexString(decimalInput);
                outputText.setText(hexAnswer);
            } else if (typeOfOperation == "binary" && endingOperation == "binary") {
                outputText.setText(userInput);
            } else if (typeOfOperation == "binary" && endingOperation == "decimal") {
                int decimalAnswer;
                String stringBinary;
                decimalAnswer = Integer.parseInt(userInput, 2);
                stringBinary = Integer.toString(decimalAnswer);
                outputText.setText(stringBinary);
            } else if (typeOfOperation == "binary" && endingOperation == "hexadecimal") {
                int hexAnswer;
                String stringBinary;
                hexAnswer = Integer.parseInt(userInput, 2);
                stringBinary = Integer.toHexString(hexAnswer);
                outputText.setText(stringBinary);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "hexadecimal") {
                outputText.setText(userInput);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "decimal") {
                int decimalAnswer;
                String stringHex;
                decimalAnswer = Integer.parseInt(userInput, 16);
                stringHex = Integer.toString(decimalAnswer);
                outputText.setText(stringHex);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "binary") {
                int hexAnswer;
                String stringBinary;
                hexAnswer = Integer.parseInt(userInput, 16);
                stringBinary = Integer.toBinaryString(hexAnswer);
                outputText.setText(stringBinary);
            }
            
        });

        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(outputText.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
            copyButton.setText("Copied!");
        });


        buttonPanel.add(binary);
        buttonPanel.add(decimal);
        buttonPanel.add(hexadecimal);
        buttonOutPanel.add(binaryOut);
        buttonOutPanel.add(decimalOut);
        buttonOutPanel.add(hexadecimalOut);
        convertPanel.add(convert);
        userPanel.add(input);
        heading.add(header);
        version.add(versionText);
        output.add(outputText);
        copy.add(copyButton);
        mainPanel.add(heading);
        mainPanel.add(version);
        mainPanel.add(userPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(buttonOutPanel);
        mainPanel.add(convertPanel);
        mainPanel.add(output);
        mainPanel.add(copy);
        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}

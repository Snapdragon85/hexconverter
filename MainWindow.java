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

        JPanel mainPanel = new JPanel(); //the main panel everything is in
        JPanel buttonPanel = new JPanel(); //starting conversion buttons
        JPanel buttonOutPanel = new JPanel(); //ending conversion buttons
        JPanel convertPanel = new JPanel(); //convert button
        JPanel userPanel = new JPanel(); //user input text entry
        JPanel heading = new JPanel(); //heading JLabel panel
        JPanel version = new JPanel(); //version next to heading JLabel
        JPanel output = new JPanel(); //output answer
        JPanel copy = new JPanel(); //copy to clipboard button

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        userPanel.setLayout(new GridBagLayout());
        buttonPanel.setLayout(new GridBagLayout());
        buttonOutPanel.setLayout(new GridBagLayout());
        convertPanel.setLayout(new GridBagLayout());
        heading.setLayout(new GridBagLayout());
        version.setLayout(new GridBagLayout());
        output.setLayout(new GridBagLayout());
        copy.setLayout(new GridBagLayout());
        
        //starting operation
        JButton binary = new JButton("Binary");
        binary.setFocusPainted(false);
        JButton decimal = new JButton("Decimal");
        decimal.setFocusPainted(false);
        JButton hexadecimal = new JButton("Hexadecimal");
        hexadecimal.setFocusPainted(false);

        //converting to
        JButton binaryOut = new JButton("Binary");
        binaryOut.setFocusPainted(false);
        JButton decimalOut = new JButton("Decimal");
        decimalOut.setFocusPainted(false);
        JButton hexadecimalOut = new JButton("Hexadecimal");
        hexadecimalOut.setFocusPainted(false);

        JButton convert = new JButton("Convert");
        convert.setFocusPainted(false);
        JTextField input = new JTextField(20);

        JButton copyButton = new JButton("Copy");
        copyButton.setFocusPainted(false);

        //title
        JLabel header = new JLabel("Hexadecimal Converter by SnapDragon85");
        JLabel versionText = new JLabel("version: 1.0");

        JLabel outputText = new JLabel("");

        //starting operation buttons
        binary.addActionListener(e -> {
            typeOfOperation = "binary";
            System.out.println(typeOfOperation);
            binary.setBackground(Color.BLACK);
            binary.setForeground(Color.WHITE);
            decimal.setBackground(null);
            decimal.setForeground(Color.BLACK);
            hexadecimal.setBackground(null);
            hexadecimal.setForeground(Color.BLACK);
        });
            
        decimal.addActionListener(e -> {
            typeOfOperation = "decimal";
            System.out.println(typeOfOperation);
            binary.setBackground(null);
            binary.setForeground(Color.BLACK);
            decimal.setBackground(Color.BLACK);
            decimal.setForeground(Color.WHITE);
            hexadecimal.setBackground(null);
            hexadecimal.setForeground(Color.BLACK);
        });

        hexadecimal.addActionListener(e -> {
            typeOfOperation = "hexadecimal";
            System.out.println(typeOfOperation);
            binary.setBackground(null);
            binary.setForeground(Color.BLACK);
            decimal.setBackground(null);
            decimal.setForeground(Color.BLACK);
            hexadecimal.setBackground(Color.BLACK);
            hexadecimal.setForeground(Color.WHITE);
        });

        //ending operation buttons
        binaryOut.addActionListener(e -> {
            endingOperation = "binary";
            System.out.println(endingOperation);
            binaryOut.setBackground(Color.BLACK);
            binaryOut.setForeground(Color.WHITE);
            decimalOut.setBackground(null);
            decimalOut.setForeground(Color.BLACK);
            hexadecimalOut.setBackground(null);
            hexadecimalOut.setForeground(Color.BLACK);
        });
            
        decimalOut.addActionListener(e -> {
            endingOperation = "decimal";
            System.out.println(endingOperation);
            binaryOut.setBackground(null);
            binaryOut.setForeground(Color.BLACK);
            decimalOut.setBackground(Color.BLACK);
            decimalOut.setForeground(Color.WHITE);
            hexadecimalOut.setBackground(null);
            hexadecimalOut.setForeground(Color.BLACK);
        });

        hexadecimalOut.addActionListener(e -> {
            endingOperation = "hexadecimal";
            System.out.println(endingOperation);
            binaryOut.setBackground(null);
            binaryOut.setForeground(Color.BLACK);
            decimalOut.setBackground(null);
            decimalOut.setForeground(Color.BLACK);
            hexadecimalOut.setBackground(Color.BLACK);
            hexadecimalOut.setForeground(Color.WHITE);
        });


        //all the conversion math
        convert.addActionListener(e -> {
            String userInput = input.getText();
            System.out.println("Converting " + typeOfOperation + " to " + endingOperation + "!");
            if (typeOfOperation == "decimal" && endingOperation == "decimal") {
                outputText.setText(userInput);
            }
            if (typeOfOperation == "decimal" && endingOperation == "binary") {
                String binaryAnswer;
                int decimalInput = Integer.parseInt(userInput); //turns decimal string to int
                binaryAnswer = Integer.toBinaryString(decimalInput); //turns int to binary
                outputText.setText(binaryAnswer);
            } else if (typeOfOperation == "decimal" && endingOperation == "hexadecimal") {
                String hexAnswer;
                int decimalInput = Integer.parseInt(userInput); //turns decimal to int
                hexAnswer = Integer.toHexString(decimalInput); //turns int to hex
                outputText.setText(hexAnswer);
            } else if (typeOfOperation == "binary" && endingOperation == "binary") {
                outputText.setText(userInput);
            } else if (typeOfOperation == "binary" && endingOperation == "decimal") {
                int decimalAnswer;
                String stringBinary;
                decimalAnswer = Integer.parseInt(userInput, 2); //turns binary input string into binary int
                stringBinary = Integer.toString(decimalAnswer); //turns binary int to decimal string
                outputText.setText(stringBinary);
            } else if (typeOfOperation == "binary" && endingOperation == "hexadecimal") {
                int hexAnswer;
                String stringBinary;
                hexAnswer = Integer.parseInt(userInput, 2); //turns binary input string into binary int
                stringBinary = Integer.toHexString(hexAnswer); //turns binary int to hex string
                outputText.setText(stringBinary);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "hexadecimal") {
                outputText.setText(userInput);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "decimal") {
                int decimalAnswer;
                String stringHex;
                decimalAnswer = Integer.parseInt(userInput, 16); // turns hex input string into hex int
                stringHex = Integer.toString(decimalAnswer); // turns hex int into decimal string
                outputText.setText(stringHex);
            } else if (typeOfOperation == "hexadecimal" && endingOperation == "binary") {
                int hexAnswer;
                String stringBinary;
                hexAnswer = Integer.parseInt(userInput, 16); //turns hex input string into hex int
                stringBinary = Integer.toBinaryString(hexAnswer); //turns hex int into binary string
                outputText.setText(stringBinary);
            }
            
        });

        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(outputText.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null); //copies outputText to clipboard
            copyButton.setText("Copied!");
        });


        //all starting buttons
        buttonPanel.add(binary);
        buttonPanel.add(decimal);
        buttonPanel.add(hexadecimal);

        //all ending buttons
        buttonOutPanel.add(binaryOut);
        buttonOutPanel.add(decimalOut);
        buttonOutPanel.add(hexadecimalOut);

        convertPanel.add(convert); //convert button
        userPanel.add(input); //user input
        heading.add(header); //heading
        version.add(versionText); //version next to heading
        output.add(outputText); //output
        copy.add(copyButton); //clipboard

        //everything into one main panel
        mainPanel.add(heading);
        mainPanel.add(version);
        mainPanel.add(userPanel);
        mainPanel.add(buttonPanel);
        mainPanel.add(buttonOutPanel);
        mainPanel.add(convertPanel);
        mainPanel.add(output);
        mainPanel.add(copy);

        //add the main panel
        window.add(mainPanel);
    }

    public void show() {
        window.setVisible(true); //show the window
    }
}


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Calculator extends JFrame implements ActionListener, KeyListener {

    private JTextField display;
    private JPanel panel;

    public Calculator() {
        setTitle("Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.PLAIN, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.DARK_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        int x = 0;
        int y = 0;
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, 24));
            button.addActionListener(this);
            button.setFocusPainted(false);

            if (text.equals("=")) {
                button.setBackground(new Color(255, 159, 67));
                gbc.gridwidth = 2;
                gbc.gridx = x;
                gbc.gridy = y;
                x += 2;
            } else {
                if (text.equals("C")) {
                    button.setBackground(new Color(255, 99, 71));
                } else if (Character.isDigit(text.charAt(0)) || text.equals(".")) {
                    button.setBackground(Color.LIGHT_GRAY);
                } else {
                    button.setBackground(new Color(255, 159, 67));
                }
                gbc.gridwidth = 1;
                gbc.gridx = x;
                gbc.gridy = y;
                x++;
            }

            panel.add(button, gbc);

            if (x > 3) {
                x = 0;
                y++;
            }
        }

        add(panel, BorderLayout.CENTER);

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        handleCommand(command);
    }

    private void handleCommand(String command) {
        if (command.equals("C")) {
            display.setText("");
        } else if (command.equals("=")) {
            try {
                String expression = display.getText();
                Object result = new javax.script.ScriptEngineManager().getEngineByName("JavaScript").eval(expression);
                display.setText(result.toString());
            } catch (Exception ex) {
                display.setText("Error");
            }
        } else {
            display.setText(display.getText() + command);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char keyChar = e.getKeyChar();
        String validChars = "0123456789./*+-";
        if (validChars.indexOf(keyChar) != -1) {
            handleCommand(String.valueOf(keyChar));
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("Key pressed: " + e.getKeyCode());
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            handleCommand("=");
        } else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE || e.getKeyCode() == KeyEvent.VK_DELETE) {
            handleCommand("C");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}

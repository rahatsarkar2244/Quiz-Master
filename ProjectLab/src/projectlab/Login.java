//Login Class
package projectlab;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {

    JButton submit, back;
    JTextField tfname;
    JPasswordField tfpassword;

    // Default credentials
    String defaultUsername1 = "Sabbir";
    String defaultUsername2 = "Rony";
    String defaultUsername3 = "Shuvo";
    String defaultPassword1 = "1234";
    String defaultPassword2 = "5678";
    String defaultPassword3 = "4321";

    Login() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/Login.jpg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 600, 500);
        add(image);

        JLabel heading = new JLabel("Quiz Master");
        heading.setBounds(750, 60, 300, 45);
        heading.setFont(new Font("Roboto", Font.BOLD, 40));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel name = new JLabel("Enter Your Name");
        name.setBounds(810, 150, 300, 20);
        name.setFont(new Font("Rubik", Font.BOLD, 18));
        name.setForeground(new Color(30, 144, 254));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(735, 200, 300, 25);
        tfname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(tfname);

        JLabel passwordLabel = new JLabel("Enter Your Password");
        passwordLabel.setBounds(810, 250, 300, 20);
        passwordLabel.setFont(new Font("Rubik", Font.BOLD, 18));
        passwordLabel.setForeground(new Color(30, 144, 254));
        add(passwordLabel);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(735, 300, 300, 25);
        tfpassword.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(tfpassword);

        submit = new JButton("Submit");
        submit.setBounds(825, 370, 120, 25);
        submit.setBackground(new Color(30, 144, 254));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        back = new JButton("Back");
        back.setBounds(735, 370, 80, 25);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(1200, 500);
        setLocation(200, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String enteredUsername = tfname.getText();
            char[] enteredPassword = tfpassword.getPassword();
            String enteredPasswordStr = new String(enteredPassword);

            // Check if entered credentials match the default ones
            if ((enteredUsername.equals(defaultUsername1) && enteredPasswordStr.equals(defaultPassword1))
                    || (enteredUsername.equals(defaultUsername2) && enteredPasswordStr.equals(defaultPassword2))
                    || (enteredUsername.equals(defaultUsername3) && enteredPasswordStr.equals(defaultPassword3))) {

                setVisible(false);
                new Rules(enteredUsername); // Pass the username to the Rules class
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

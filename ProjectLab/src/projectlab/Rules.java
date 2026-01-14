//Rules Class
package projectlab;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener {

    JButton start;
    JButton back;
    String username;

    public static String text() {
        return "<html>"
                + "Answer Selection: Participants must select an answer for each question before moving to the next question.<br>"
                + "Timer Management: Participants must answer each question within the allotted time. The timer will automatically move to the next question if the time runs out.<br>"
                + "Single Selection: Only one option can be selected as the answer for each question. Participants cannot select multiple options.<br>"
                + "Submission: Participants must submit their answers before the quiz ends. Once submitted, answers cannot be changed.<br>"
                + "No Skipping: Participants cannot skip questions. They must attempt each question in sequence.<br>"
                + "Scoring: The scoring is based on the correctness of the answers. Each correct answer earns 10 points, while incorrect or unanswered questions do not earn any points.<br>"
                + "Fair Play: Participants must refrain from any form of cheating or unauthorized assistance during the quiz.<br>"
                + "User Interface Interaction: Participants must interact with the quiz interface (e.g., selecting options, clicking buttons) using the provided controls only.<br>"
                + "Visibility: Participants must ensure that they can view the quiz interface clearly and that there are no visibility issues during the quiz.<br>"
                + "Respect: Participants must maintain respectful behavior towards the quiz organizer and fellow participants throughout the quiz duration.<br>"
                + "</html>";
    }

    Rules(String username) {
        this.username = username;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        JLabel heading = new JLabel("Welcome to Quiz Master, " + username + "!");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Roboto", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel rules = new JLabel();
        rules.setBounds(30, 70, 700, 350);
        rules.setFont(new Font("Roboto", Font.PLAIN, 15));
        rules.setText(text());
        add(rules);

        back = new JButton("Back");
        back.setBounds(250, 500, 100, 30);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        start = new JButton("Start");
        start.setBounds(400, 500, 100, 30);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);

        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            remove(start);
            remove(back);
            addSubjectButtons();
            revalidate();
            repaint();
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Login();
        } else if (ae.getActionCommand().equals("CSE")) {
            setVisible(false);
            new Quiz(username, "CSE"); // Pass the subject name as an argument
        } else if (ae.getActionCommand().equals("English")) {
            setVisible(false);
            new Quiz(username, "English");
        } else if (ae.getActionCommand().equals("Math")) {
            setVisible(false);
            new Quiz(username, "Math");
        }

    }

    private void addSubjectButtons() {
        JButton cseButton = new JButton("CSE");
        cseButton.setBounds(250, 500, 100, 30);
        cseButton.addActionListener(this);
        add(cseButton);

        JButton englishButton = new JButton("English");
        englishButton.setBounds(360, 500, 100, 30);
        englishButton.addActionListener(this);
        add(englishButton);

        JButton mathButton = new JButton("Math");
        mathButton.setBounds(470, 500, 100, 30);
        mathButton.addActionListener(this);
        add(mathButton);
    }

    public static void main(String[] args) {
        new Rules("User");
    }
}

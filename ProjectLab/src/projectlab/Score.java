//Score Class
package projectlab;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Score extends JFrame implements ActionListener {

    String username;
    int score;

    Score(String name, int score) {
        this.username = name;
        this.score = score;

        setBounds(400, 150, 750, 550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/Score.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 200, 300, 250);
        add(image);

        JLabel heading = new JLabel("Congratulations! You completed the quiz successfully.");
        heading.setBounds(45, 30, 700, 30);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 26));
        add(heading);

        JLabel lblscore = new JLabel("Your score is " + score);
        lblscore.setBounds(350, 200, 300, 30);
        lblscore.setFont(new Font("Tahoma", Font.PLAIN, 26));
        add(lblscore);

        int highestScore = getHighestScore();
        JLabel lblHighestScore = new JLabel("All-time best score: " + highestScore);
        lblHighestScore.setBounds(350, 250, 300, 30);
        lblHighestScore.setFont(new Font("Tahoma", Font.PLAIN, 26));
        add(lblHighestScore);

        JButton submit = new JButton("Play Again");
        submit.setBounds(380, 320, 120, 30);
        submit.setBackground(new Color(30, 144, 255));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        writeScoreToFile();

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Login();
    }

    public void writeScoreToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("scores.txt", true));
            writer.write(username + ": " + score);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getHighestScore() {
        int highestScore = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("scores.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(": ");
                int currentScore = Integer.parseInt(parts[1]);
                if (currentScore > highestScore) {
                    highestScore = currentScore;
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return highestScore;
    }

    public static void main(String[] args) {
        new Score("User", 0);
    }
}


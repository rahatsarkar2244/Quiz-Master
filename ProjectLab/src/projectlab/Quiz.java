//Quiz Class
package projectlab;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Quiz extends JFrame implements ActionListener {

    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    JLabel qno, question, progressLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup groupoptions;
    JButton next, submit;
    JLabel timerLabel;
    Timer timer;
    int counter = 10;

    public static int ans_given = 0;
    public static int count = 0;
    public static int score = 0;

    String name;

    Quiz(String name, String subject) {
        this.name = name;
        setBounds(100, 100, 1000, 600);
        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // Header Image
        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/Quiz.jpg"));
        JLabel image = new JLabel(i1);
        image.setPreferredSize(new Dimension(1000, 200));
        add(image, BorderLayout.NORTH);

        // Question and Options Panel
        JPanel questionPanel = new JPanel();
        questionPanel.setLayout(new BoxLayout(questionPanel, BoxLayout.Y_AXIS));
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        qno = new JLabel();
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        questionPanel.add(qno);

        question = new JLabel();
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        questionPanel.add(question);

        opt1 = new JRadioButton();
        opt1.setFont(new Font("Dialog", Font.PLAIN, 20));
        opt1.setBackground(Color.WHITE);
        questionPanel.add(opt1);

        opt2 = new JRadioButton();
        opt2.setFont(new Font("Dialog", Font.PLAIN, 20));
        opt2.setBackground(Color.WHITE);
        questionPanel.add(opt2);

        opt3 = new JRadioButton();
        opt3.setFont(new Font("Dialog", Font.PLAIN, 20));
        opt3.setBackground(Color.WHITE);
        questionPanel.add(opt3);

        opt4 = new JRadioButton();
        opt4.setFont(new Font("Dialog", Font.PLAIN, 20));
        opt4.setBackground(Color.WHITE);
        questionPanel.add(opt4);

        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);

        add(questionPanel, BorderLayout.CENTER);

        // Navigation and Timer Panel
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        navigationPanel.setBackground(Color.WHITE);

        progressLabel = new JLabel("Question: 1/10");
        progressLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        navigationPanel.add(progressLabel);

        timerLabel = new JLabel("Time left: 10s");
        timerLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        timerLabel.setForeground(Color.RED);
        navigationPanel.add(timerLabel);

        next = new JButton("Next");
        next.setFont(new Font("Tahoma", Font.PLAIN, 22));
        next.setBackground(new Color(30, 144, 255));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        navigationPanel.add(next);

        submit = new JButton("Submit");
        submit.setFont(new Font("Tahoma", Font.PLAIN, 22));
        submit.setBackground(new Color(30, 144, 255));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setEnabled(false);
        navigationPanel.add(submit);

        add(navigationPanel, BorderLayout.SOUTH);

        // Timer
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timerLabel.setText("Time left: " + counter + "s");
                counter--;
                if (counter < 0) {
                    timer.stop();
                    opt1.setEnabled(false);
                    opt2.setEnabled(false);
                    opt3.setEnabled(false);
                    opt4.setEnabled(false);
                    next.setEnabled(true);
                    submit.setEnabled(true);
                    counter = 10;
                }
            }
        });
        timer.start();

        // Initialize quiz questions based on subject
        if (subject.equals("CSE")) {
            cse();
        } else if (subject.equals("English")) {
            English();
        } else if (subject.equals("Math")) {
            Math();
        }

        start(count);
        setVisible(true);
    }


    public void cse() {
        questions[0][0] = "Which is used to find and fix bugs in the Java programs.Which is used to find and fix bugs in the Jav?";
        questions[0][1] = "JVM";
        questions[0][2] = "JDB";
        questions[0][3] = "JDK";
        questions[0][4] = "JRE";

        questions[1][0] = "What is the return type of the hashCode() method in the Object class?";
        questions[1][1] = "int";
        questions[1][2] = "Object";
        questions[1][3] = "long";
        questions[1][4] = "void";

        questions[2][0] = "Which package contains the Random class?";
        questions[2][1] = "java.util package";
        questions[2][2] = "java.lang package";
        questions[2][3] = "java.awt package";
        questions[2][4] = "java.io package";

        questions[3][0] = "An interface with no fields or methods is known as?";
        questions[3][1] = "Runnable Interface";
        questions[3][2] = "Abstract Interface";
        questions[3][3] = "Marker Interface";
        questions[3][4] = "CharSequence Interface";

        questions[4][0] = "In which memory a String is stored, when we create a string using new operator?";
        questions[4][1] = "Stack";
        questions[4][2] = "String memory";
        questions[4][3] = "Random storage space";
        questions[4][4] = "Heap memory";

        questions[5][0] = "Which of the following is a marker interface?";
        questions[5][1] = "Runnable interface";
        questions[5][2] = "Remote interface";
        questions[5][3] = "Readable interface";
        questions[5][4] = "Result interface";

        questions[6][0] = "Which keyword is used for accessing the features of a package?";
        questions[6][1] = "import";
        questions[6][2] = "package";
        questions[6][3] = "extends";
        questions[6][4] = "export";

        questions[7][0] = "In java, jar stands for?";
        questions[7][1] = "Java Archive Runner";
        questions[7][2] = "Java Archive";
        questions[7][3] = "Java Application Resource";
        questions[7][4] = "Java Application Runner";

        questions[8][0] = "Which of the following is a mutable class in java?";
        questions[8][1] = "java.lang.StringBuilder";
        questions[8][2] = "java.lang.Short";
        questions[8][3] = "java.lang.Byte";
        questions[8][4] = "java.lang.String";

        questions[9][0] = "Which of the following option leads to the portability and security of Java?";
        questions[9][1] = "Bytecode is executed by JVM";
        questions[9][2] = "The applet makes the Java code secure and portable";
        questions[9][3] = "Use of exception handling";
        questions[9][4] = "Dynamic binding between objects";

        answers[0][1] = "JDB";
        answers[1][1] = "int";
        answers[2][1] = "java.util package";
        answers[3][1] = "Marker Interface";
        answers[4][1] = "Heap memory";
        answers[5][1] = "Remote interface";
        answers[6][1] = "import";
        answers[7][1] = "Java Archive";
        answers[8][1] = "java.lang.StringBuilder";
        answers[9][1] = "Bytecode is executed by JVM";

    }

    public void English() {
        questions[0][0] = "They themselves admitted the misconduct.";
        questions[0][1] = "Emphatic pronoun";
        questions[0][2] = "Personal pronoun";
        questions[0][3] = "Demonstrative pronoun";
        questions[0][4] = "Reflexive pronoun";

        questions[1][0] = "Swimming is an effective exercise.";
        questions[1][1] = "Present participle";
        questions[1][2] = "Past participle";
        questions[1][3] = "Infinitive";
        questions[1][4] = "Gerund";

        questions[2][0] = "The bird flies in the air without any fear.";
        questions[2][1] = "Transitive verb";
        questions[2][2] = "Intransitive verb";
        questions[2][3] = "Linking verb";
        questions[2][4] = "Helping verb";

        questions[3][0] = "She told me a long story in an interesting way.";
        questions[3][1] = "Direct object";
        questions[3][2] = "Indirect object";
        questions[3][3] = "Possessive pronoun";
        questions[3][4] = "Subject";

        questions[4][0] = "He eats very little and yet he is very healthy.";
        questions[4][1] = "Adjective";
        questions[4][2] = "Adverb";
        questions[4][3] = "Complement";
        questions[4][4] = "Object";

        questions[5][0] = "The prime minister has declassified the government document.";
        questions[5][1] = "Segregated";
        questions[5][2] = "Announced";
        questions[5][3] = "Released";
        questions[5][4] = "Formed";

        questions[6][0] = "In the whole world, women must be granted right to vote in all the constituencies.";
        questions[6][1] = "Statute";
        questions[6][2] = "Legislation";
        questions[6][3] = "Ballot-papers";
        questions[6][4] = "Suffrage";

        questions[7][0] = "Because of this injury, you might feel pain in your arm or leg.";
        questions[7][1] = "Body parts";
        questions[7][2] = "Limb";
        questions[7][3] = "Pins";
        questions[7][4] = "Jots";

        questions[8][0] = "The exam questions sometimes leave students bewildered as to its context.";
        questions[8][1] = "Confused";
        questions[8][2] = "Astonished";
        questions[8][3] = "Mixed";
        questions[8][4] = "Frustrated";

        questions[9][0] = "She could save money if she bought ________ electronics.";
        questions[9][1] = "Economical";
        questions[9][2] = "Economic";
        questions[9][3] = "Economize";
        questions[9][4] = "Economics";

        answers[0][1] = "Emphatic pronoun";
        answers[1][1] = "Gerund";
        answers[2][1] = "Intransitive verb";
        answers[3][1] = "Indirect object";
        answers[4][1] = "Adverb";
        answers[5][1] = "Released";
        answers[6][1] = "Suffrage";
        answers[7][1] = "Limb";
        answers[8][1] = "Confused";
        answers[9][1] = "Economical";

    }

    public void Math() {
        questions[0][0] = "What is the sum of 130+125+191?";
        questions[0][1] = "335";
        questions[0][2] = "456";
        questions[0][3] = "446";
        questions[0][4] = "426";

        questions[1][0] = "If we minus 712 from 1500, how much do we get?";
        questions[1][1] = "788";
        questions[1][2] = "778";
        questions[1][3] = "768";
        questions[1][4] = "758";

        questions[2][0] = "50 times of 8 is equal to:";
        questions[2][1] = "80";
        questions[2][2] = "400";
        questions[2][3] = "800";
        questions[2][4] = "4000";

        questions[3][0] = "110 divided by 10 is:";
        questions[3][1] = "11";
        questions[3][2] = "10";
        questions[3][3] = "5";
        questions[3][4] = "None of these";

        questions[4][0] = "20+(90÷2) is equal to:";
        questions[4][1] = "50";
        questions[4][2] = "55";
        questions[4][3] = "65";
        questions[4][4] = "60";

        questions[5][0] = "The product of 82 and 5 is:";
        questions[5][1] = "400";
        questions[5][2] = "410";
        questions[5][3] = "420";
        questions[5][4] = "None of these";

        questions[6][0] = "Find the missing terms in multiple of 3: 3, 6, 9, __, 15";
        questions[6][1] = "10";
        questions[6][2] = "11";
        questions[6][3] = "12";
        questions[6][4] = "13";

        questions[7][0] = "Solve 24÷8+2.";
        questions[7][1] = "5";
        questions[7][2] = "6";
        questions[7][3] = "8";
        questions[7][4] = "12";

        questions[8][0] = "Solve: 300 – (150×2)";
        questions[8][1] = "150";
        questions[8][2] = "100";
        questions[8][3] = "50";
        questions[8][4] = "0";

        questions[9][0] = "The product of 121 x 0 x 200 x 25 is";
        questions[9][1] = "1500";
        questions[9][2] = "0";
        questions[9][3] = "4000";
        questions[9][4] = "None of these";

        answers[0][1] = "446";
        answers[1][1] = "788";
        answers[2][1] = "400";
        answers[3][1] = "11";
        answers[4][1] = "65";
        answers[5][1] = "410";
        answers[6][1] = "12";
        answers[7][1] = "5";
        answers[8][1] = "0";
        answers[9][1] = "0";

    }

     public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            repaint();
            opt1.setEnabled(true);
            opt2.setEnabled(true);
            opt3.setEnabled(true);
            opt4.setEnabled(true);

            ans_given = 1;
            if (groupoptions.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }

            if (count == 8) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            count++;
            progressLabel.setText("Question: " + (count + 1) + "/10");
            start(count);
            counter = 10;
        } else if (ae.getSource() == submit) {
            ans_given = 1;
            if (groupoptions.getSelection() == null) {
                useranswers[count][0] = "";
            } else {
                useranswers[count][0] = groupoptions.getSelection().getActionCommand();
            }

            for (int i = 0; i < useranswers.length; i++) {
                if (useranswers[i][0].equals(answers[i][1])) {
                    score += 10;
                }
            }
            setVisible(false);
            new Score(name, score);
        }
    }

    public void start(int count) {
        qno.setText("Question " + (count + 1) + ": ");
        question.setText(questions[count][0]);
        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);

        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);

        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);

        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);

        groupoptions.clearSelection();

        timer.restart();
    }

    public static void main(String[] args) {
        new Quiz("User", "Math");
    }
}
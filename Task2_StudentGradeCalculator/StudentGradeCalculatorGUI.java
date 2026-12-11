
import javax.swing.*;
import java.awt.*;

public class StudentGradeCalculatorGUI extends JFrame {

    JTextField nameField, subjectField;
    JTextArea marksArea, resultArea;
    JButton calculateButton, clearButton;

    public StudentGradeCalculatorGUI() {

        setTitle("Student Grade Calculator");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 240, 255));

        JLabel title = new JLabel("STUDENT GRADE CALCULATOR");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(75, 20, 350, 30);
        panel.add(title);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(40, 80, 120, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 80, 250, 30);
        panel.add(nameField);

        JLabel subjectLabel = new JLabel("Number of Subjects:");
        subjectLabel.setBounds(40, 130, 140, 25);
        panel.add(subjectLabel);

        subjectField = new JTextField();
        subjectField.setBounds(180, 130, 250, 30);
        panel.add(subjectField);

        JLabel marksLabel = new JLabel("Enter Marks (one per line):");
        marksLabel.setBounds(40, 180, 250, 25);
        panel.add(marksLabel);

        marksArea = new JTextArea();
        marksArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(marksArea);
        scrollPane.setBounds(40, 210, 390, 100);
        panel.add(scrollPane);

        calculateButton = new JButton("Calculate Grade");
        calculateButton.setBounds(80, 330, 160, 40);
        calculateButton.setBackground(new Color(118, 81, 213));
        calculateButton.setForeground(Color.WHITE);
        panel.add(calculateButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(260, 330, 120, 40);
        panel.add(clearButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.BOLD, 15));

        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setBounds(40, 390, 390, 130);
        panel.add(resultScroll);

        calculateButton.addActionListener(e -> calculateGrade());
        clearButton.addActionListener(e -> clearFields());

        add(panel);
        setVisible(true);
    }

    private void calculateGrade() {

        try {

            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter student name!");
                return;
            }

            int subjects = Integer.parseInt(subjectField.getText().trim());

            if (subjects <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a valid number of subjects!");
                return;
            }

            String[] marks = marksArea.getText().trim().split("\\s+");

            if (marksArea.getText().trim().isEmpty() || marks.length != subjects) {
                JOptionPane.showMessageDialog(this,
                    "Please enter exactly " + subjects + " marks!");
                return;
            }

            int total = 0;

            for (String mark : marks) {

                int m = Integer.parseInt(mark);

                if (m < 0 || m > 100) {
                    JOptionPane.showMessageDialog(this,
                        "Marks must be between 0 and 100!");
                    return;
                }

                total += m;
            }

            double percentage = (double) total / subjects;

            String grade;

            if (percentage >= 90)
                grade = "A+";
            else if (percentage >= 80)
                grade = "A";
            else if (percentage >= 70)
                grade = "B";
            else if (percentage >= 60)
                grade = "C";
            else if (percentage >= 50)
                grade = "D";
            else
                grade = "F";

            resultArea.setText(
                "STUDENT RESULT\n\n" +
                "Name       : " + name + "\n" +
                "Total Marks: " + total + "/" + (subjects * 100) + "\n" +
                String.format("Percentage : %.2f%%\n", percentage) +
                "Grade      : " + grade
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Please enter valid numeric values!");

        }
    }

    private void clearFields() {

        nameField.setText("");
        subjectField.setText("");
        marksArea.setText("");
        resultArea.setText("");

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new StudentGradeCalculatorGUI()
        );

    }
}

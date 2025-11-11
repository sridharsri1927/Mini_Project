package sri;

import javax.swing.*;
import java.awt.*;
import sri.Idea;
import sri.IdeaClient;

public class IdeaUI extends JFrame {
    private JTextField titleField, submitterField;
    private JTextArea descArea, displayArea;
    private JButton submitBtn, viewBtn;

    public IdeaUI() {
        setTitle("Innovation Idea Submission & Review Tracker");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Description:"));
        descArea = new JTextArea(3, 20);
        inputPanel.add(new JScrollPane(descArea));

        inputPanel.add(new JLabel("Submitter:"));
        submitterField = new JTextField();
        inputPanel.add(submitterField);

        submitBtn = new JButton("Submit Idea");
        viewBtn = new JButton("View All Ideas");
        inputPanel.add(submitBtn);
        inputPanel.add(viewBtn);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        submitBtn.addActionListener(e -> {
            Idea idea = new Idea(titleField.getText(),
                                 descArea.getText(),
                                 submitterField.getText(),
                                 "Pending");
            String response = IdeaClient.submitIdea(idea);
            JOptionPane.showMessageDialog(this, response);
        });

        viewBtn.addActionListener(e -> {
            String allIdeas = IdeaClient.fetchAllIdeas();
            displayArea.setText(allIdeas);
        });
    }

    public static void main(String[] args) {
        new IdeaUI().setVisible(true);
    }
    
}

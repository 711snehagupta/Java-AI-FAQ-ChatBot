import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBot extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatBot() {

        setTitle("AI FAQ ChatBot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! I am your AI ChatBot.\n");
        chatArea.append("Bot: Ask me about Java, Python, NLP, AI, ML, SQL, HTML, CSS, etc.\n\n");

        setVisible(true);
    }

    private String getResponse(String input) {

        input = input.toLowerCase().trim();

        if (input.contains("hello") || input.equals("hi")) {
            return "Hello! How can I help you today?";
        }

        else if (input.contains("how are you")) {
            return "I'm doing great! Thanks for asking.";
        }

        else if (input.contains("your name")) {
            return "I am a Java AI ChatBot.";
        }

        else if (input.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }

        else if (input.contains("python")) {
            return "Python is widely used in AI, Machine Learning, and Data Science.";
        }

        else if (input.contains("machine learning")) {
            return "Machine Learning enables computers to learn from data without explicit programming.";
        }

        else if (input.contains("artificial intelligence") || input.equals("ai")) {
            return "Artificial Intelligence is the simulation of human intelligence by machines.";
        }

        else if (input.contains("nlp")) {
            return "NLP stands for Natural Language Processing.";
        }

        else if (input.contains("sql")) {
            return "SQL is used to manage and query relational databases.";
        }

        else if (input.contains("database")) {
            return "A database is an organized collection of data.";
        }

        else if (input.contains("html")) {
            return "HTML is used to create web page structure.";
        }

        else if (input.contains("css")) {
            return "CSS is used to style web pages.";
        }

        else if (input.contains("javascript")) {
            return "JavaScript makes web pages interactive.";
        }

        else if (input.contains("django")) {
            return "Django is a Python framework used for web development.";
        }

        else if (input.contains("spring boot")) {
            return "Spring Boot is a Java framework used for building web applications.";
        }

        else if (input.contains("c++")) {
            return "C++ is a powerful programming language used for system and application development.";
        }

        else if (input.contains("internship")) {
            return "Internships help students gain practical industry experience.";
        }

        else if (input.contains("project")) {
            return "Projects help you apply theoretical knowledge to real-world problems.";
        }

        else if (input.contains("github")) {
            return "GitHub is a platform for hosting and sharing code repositories.";
        }

        else if (input.contains("linkedin")) {
            return "LinkedIn is a professional networking platform.";
        }

        else if (input.contains("bye")) {
            return "Goodbye! Have a wonderful day.";
        }

        else {
            return "Sorry, I don't understand that question. Try asking about Java, Python, AI, NLP, SQL, HTML, CSS, or Machine Learning.";
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userInput = inputField.getText();

        if (!userInput.isEmpty()) {

            chatArea.append("You: " + userInput + "\n");

            String response = getResponse(userInput);

            chatArea.append("Bot: " + response + "\n\n");

            inputField.setText("");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ChatBot());
    }
}
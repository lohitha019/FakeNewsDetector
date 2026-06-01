import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FakeNewsFrame extends JFrame implements ActionListener {

    JLabel titleLabel;
    JLabel inputLabel;
    JTextField newsField;
    JButton checkButton;
    JLabel resultLabel;

    public FakeNewsFrame() {

        setTitle("Fake News Detector");
        setSize(500, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        titleLabel = new JLabel("FAKE NEWS DETECTOR");
        titleLabel.setBounds(150, 20, 200, 30);
        add(titleLabel);

        inputLabel = new JLabel("Enter News:");
        inputLabel.setBounds(50, 80, 100, 25);
        add(inputLabel);

        newsField = new JTextField();
        newsField.setBounds(150, 80, 250, 25);
        add(newsField);

        checkButton = new JButton("Check");
        checkButton.setBounds(180, 130, 100, 30);
        checkButton.addActionListener(this);
        add(checkButton);

        resultLabel = new JLabel("");
        resultLabel.setBounds(120, 190, 300, 30);
        add(resultLabel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String news = newsField.getText();

        boolean result = NewsDetector.isFakeNews(news);

        if (result) {
            resultLabel.setText("⚠ Potential Fake News Detected");
        } else {
            resultLabel.setText("✔ Likely Real News");
        }
    }

    public static void main(String[] args) {
        new FakeNewsFrame();
    }
}
  // Add components to the frame
    import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public  class Sortinary {
    public static void main(String[] args) {
        // Create a JFrame
        JFrame frame = new JFrame("Sortinary Program - Read More Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        String fullText = "I have a positive attitude . "
                        +"I always looks forward to lean new things and i never give up which selected once";

        String shortText = fullText.substring(0, 50) + "...";  // Display first 50 characters

        JLabel label = new JLabel(shortText);
        label.setBounds(20, 20, 350, 20);

        JButton readMoreButton = new JButton("Read More");
        readMoreButton.setBounds(20, 50, 120, 30);

        readMoreButton.addActionListener(new ActionListener() {
            private boolean isFullTextDisplayed = false;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (isFullTextDisplayed) {
                    label.setText(shortText);
                    readMoreButton.setText("Read More");
                } else {
                    label.setText(fullText);
                    readMoreButton.setText("Read Less");
                }
                isFullTextDisplayed = !isFullTextDisplayed;
            }
        });

        frame.add(label);
        frame.add(readMoreButton);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}

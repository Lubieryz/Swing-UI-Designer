import javax.swing.*;

public class SimpleTest {
    private JPanel panel1;
    private JLabel myLabel;
    private JButton actionButton;

    SimpleTest(){
        actionButton.addActionListener(e -> myLabel.setText("Witaj w Swing!"));
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("SimpleTest");
        frame.setContentPane(new SimpleTest().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(400, 400);
        frame.setVisible(true);
    }
}

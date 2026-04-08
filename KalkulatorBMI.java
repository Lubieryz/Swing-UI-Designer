import javax.swing.*;



public class KalkulatorBMI {
    private JPanel mainPanel;
    private JTextField textField1;
    private JTextField textField2;
    private JLabel waga;
    private JLabel wzrost;
    private JButton obliczButton;
    private JLabel obliczone;

    public KalkulatorBMI() {
        obliczButton.addActionListener(e -> {
            try {
                double weight = Double.parseDouble(textField1.getText());
                double height = Double.parseDouble(textField2.getText()) / 100;
                double bmi = weight / (height * height);
                obliczone.setText(String.format("BMI: %.2f", bmi));
            } catch (NumberFormatException ex) {
                obliczone.setText("Błąd: podaj poprawne liczby!");
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Kalkulator BMI");
        frame.setContentPane(new KalkulatorBMI().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
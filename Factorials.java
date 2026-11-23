import java.math.BigInteger;
import javax.swing.JOptionPane;

public class Factorials {
    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Enter a non-negative integer:");
        if (input == null) {
            return;
        }

        try {
            int number = Integer.parseInt(input.trim());
            if (number < 0) {
                JOptionPane.showMessageDialog(null, "Please enter a non-negative integer.");
                return;
            }

            BigInteger factorial = BigInteger.ONE;
            for (int i = 2; i <= number; i++) {
                factorial = factorial.multiply(BigInteger.valueOf(i));
            }

            JOptionPane.showMessageDialog(null, number + "! = " + factorial);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid integer.");
        }
    }
}

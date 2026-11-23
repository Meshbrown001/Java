import javax.swing.JOptionPane;

public class Quadratics {
    public static void main(String[] args) {
        try {
            // Read a, b, c
            double a = Double.parseDouble(JOptionPane.showInputDialog("Enter a:"));
            double b = Double.parseDouble(JOptionPane.showInputDialog("Enter b:"));
            double c = Double.parseDouble(JOptionPane.showInputDialog("Enter c:"));

            // a = 0 means it is not a quadratic equation (can't divide by 2a)
            if (a == 0) {
                JOptionPane.showMessageDialog(null, "Not a quadratic equation (a cannot be 0).");
                return;
            }

            // Discriminant
            double d = b * b - 4 * a * c;

            if (d < 0) {
                JOptionPane.showMessageDialog(null, "Complex roots.");
            } else {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                JOptionPane.showMessageDialog(null, "x1 = " + x1 + "\nx2 = " + x2);
            }
        } catch (NumberFormatException | NullPointerException e) {
            // Non-numeric input, or the user clicked Cancel
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers only.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
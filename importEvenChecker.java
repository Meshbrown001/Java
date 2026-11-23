import javax.swing.JOptionPane;

public class importEvenChecker {
    public static void main(String[] args) {
        String text = JOptionPane.showInputDialog("Enter an integer:");

        // User clicked Cancel or closed the window
        if (text == null) {
            return;
        }

        try {
            int num = Integer.parseInt(text.trim());

            if (num % 2 == 0) {
                JOptionPane.showMessageDialog(null, num + " is an even number.");
            } else {
                JOptionPane.showMessageDialog(null, num + " is not an even number.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "\"" + text + "\" is not a valid integer.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
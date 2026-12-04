import javax.swing.JOptionPane;

public class AddIntegersWithJOptionPane {
    public static void main(String[] args) {
        // Prompt the user to enter the first number
        String inputNum1 = JOptionPane.showInputDialog("Enter the first number:");
        int num1 = Integer.parseInt(inputNum1);

        // Prompt the user to enter the second number
        String inputNum2 = JOptionPane.showInputDialog("Enter the second number:");
        int num2 = Integer.parseInt(inputNum2);

        // Add the two integers
        int sum = num1 + num2;

        // Display the result
        JOptionPane.showMessageDialog(null, "Sum of " + num1 + " and " + num2 + " is: " + sum);

        // Exit the program
        System.exit(0);
    }
}

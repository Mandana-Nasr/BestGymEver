import javax.swing.*;

public class Guessing {

    public static int guessTheNumber(int random) {
        int attempts = 0;
        int inputNumber;
        while (true) {

            try {
                inputNumber = Integer.parseInt(JOptionPane.showInputDialog("Guess the number between 1 and 100"));
                attempts++;
                if (inputNumber < 1 || inputNumber > 100) {
                    JOptionPane.showMessageDialog(null, "Invalid input!");
                    continue;
                }
                if (inputNumber < random) {
                    JOptionPane.showMessageDialog(null, "The guessed number is lower than random!");
                    continue;
                } else if (inputNumber > random) {
                    JOptionPane.showMessageDialog(null, "The guessed number is higher than random!");
                    continue;
                } else {
                    break;
                }
            }catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input!");
                continue;
            }

        }
        return attempts;
    }

    public static int randomNumber() {
        int randomNumber;
        randomNumber = (int) (Math.random() * 100) + 1;
        System.out.println("The random number is " + randomNumber);
        return randomNumber;
    }

    public static void main(String[] args) {
        int option;
        do {
            int rand = randomNumber();
            int result = guessTheNumber(rand);
            JOptionPane.showMessageDialog(null, "The number has been guessed with: " + result + " attempts!");
            option = JOptionPane.showConfirmDialog(null, "Play again?", "Yes/No", JOptionPane.YES_NO_OPTION);
        } while (option == JOptionPane.YES_OPTION);
    }

}

import javax.swing.*;

public class Miniräknare {
    public static void main(String[] args) {

        while (true) {
            String inputUttryck = JOptionPane.showInputDialog("Vänligen mata in enkel beräkning i miniräknare!");
            int antalOperator = 0, operatorIndex = 0;
            char operator = ' ';

            double numberOne = 0, numberTwo = 0;

            if (inputUttryck.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Knäpppa in ett enkelt mateuttryck!", "TOMT", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            for (int i = 1; i <= inputUttryck.length() - 1; i++) {
                char nuvarandeTacke = inputUttryck.charAt(i);
                if (nuvarandeTacke == '+' || nuvarandeTacke == '-' || nuvarandeTacke == '*' || nuvarandeTacke == '/') {
                    antalOperator++;
                    operator = nuvarandeTacke;
                    operatorIndex = i;
                }
            }
            if (antalOperator > 1) {
                JOptionPane.showMessageDialog(null, "ogiltig uttryck! Mer än en operator är inte tillåtet!", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            } else if (antalOperator == 0) {
                JOptionPane.showMessageDialog(null, "Uttrycket saknar operator!", "Warning", JOptionPane.WARNING_MESSAGE);
                continue;
            } else if (inputUttryck.substring(0, operatorIndex).isEmpty() || inputUttryck.substring(operatorIndex + 1).isEmpty()) {
                JOptionPane.showMessageDialog(null, "Knäppa in två operander!", "Warning", JOptionPane.WARNING_MESSAGE);
                continue;

            } else {
                try {
                    numberOne = Double.parseDouble(inputUttryck.substring(0, operatorIndex));
                    numberTwo = Double.parseDouble(inputUttryck.substring(operatorIndex + 1));
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Ogiltigt uttryck!", "ERROE", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

            }
            if (numberTwo == 0 && operator == '/') {
                JOptionPane.showMessageDialog(null, "Division med null är inte tillåtet", "ERROR", JOptionPane.ERROR_MESSAGE);
                continue;
            } else {
                double result=0;
                switch (operator) {
                    case '+':
                        result = numberOne + numberTwo;
                        break;
                    case '-':
                        result = numberOne - numberTwo;
                        break;
                    case '*':
                        result = numberOne * numberTwo;
                        break;
                    case '/':
                        result = numberOne / numberTwo;
                        break;
                }
                JOptionPane.showMessageDialog(null, "Resultat: " + result);
            }
        }

    }


}


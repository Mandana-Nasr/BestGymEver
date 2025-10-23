import javax.swing.*;

public class ElevatorTest {
    public static void main(String[] args) {
        int floor;
        String input;
        Elevator hiss = new Elevator(5);
        System.out.println("The elevator is on: " + hiss.where());
        while (true) {
            try {
                input = JOptionPane.showInputDialog("Enter the floor number!");
                if (input == null) {
                    break;
                } else {
                    floor = Integer.parseInt(input);
                    hiss.goTo(floor);
                    System.out.println("The elevator is on: " + hiss.where());
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}


import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DigitalHealthCenter {
    public static void main(String[] args) {

        String inputName, inputNationalId;
        int idNumer;

        Scanner scan = new Scanner(System.in);
        int choice;

        PatientsQueue patientsQueue = new PatientsQueue();


        while (true) {
            System.out.println(" ");
            System.out.println("*****Welcome to digital health center!*****");
            System.out.println("--------------------------------------------");
            System.out.println("1- Register your arrival");
            System.out.println("2- Show queue");
            System.out.println("3- Next patient");
            System.out.println("4- Cancel a patient from the queue");
            System.out.println("5- Quit");

            try {
                choice = scan.nextInt();
                scan.nextLine();
                switch (choice) {
                    case 1: {
                        inputName = JOptionPane.showInputDialog("Please enter your name: ");
                        if (inputName == null) {
                            break;
                        }
                        inputNationalId = JOptionPane.showInputDialog("Please enter your national id: ");
                        if (inputNationalId == null) {
                            break;
                        }
                        idNumer = Integer.parseInt(inputNationalId);
                        Patient p1 = new Patient(inputName, idNumer);
                        patientsQueue.addPatient(p1);
                        System.out.println("Your are now registerd and your number in queue is: " + (patientsQueue.showQueue().size() - 1));
                        break;
                    }
                    case 2: {
                        ArrayList<Patient> queueList = patientsQueue.showQueue();
                        for (Patient p : queueList) {
                            System.out.println("Name: " + p.getName() + ", National ID: " + p.getNationalId());
                        }
                        break;
                    }
                    case 3: {
                        if(patientsQueue.showQueue().isEmpty()){
                            System.out.println("There are no patients in the queue!");
                        }else {
                            String next = patientsQueue.nextPatient();
                            System.out.println("Next patient is: " + next);
                            break;
                        }
                    }
                    case 4: {
                        String cancelPatient;
                        cancelPatient=JOptionPane.showInputDialog("Please enter your national id!");
                        patientsQueue.removePatient(Integer.parseInt(cancelPatient));
                        break;
                    }
                    case 5: {
                        int exit = JOptionPane.showConfirmDialog(null,"Are you sure you want to exit?");
                        if(exit==JOptionPane.YES_OPTION) {
                            System.out.println("Thank you for using DigitalHealthCenter.");
                            System.exit(0);
                        }
                        break;
                    }

                }


            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }


    }
}


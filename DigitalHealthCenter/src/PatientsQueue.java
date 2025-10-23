import javax.swing.*;
import java.util.ArrayList;

public class PatientsQueue {

    ArrayList<Patient> patientsList;

    public PatientsQueue() {
        patientsList = new ArrayList<>();
    }

    public void addPatient(Patient p) {
        patientsList.add(p);
    }

    public void removePatient(int id) {
        for (int i = 0; i < patientsList.size(); i++) {
            if (patientsList.get(i).nationalId == id) {
                String cancelPatinet = patientsList.get(i).getName();
                int option = JOptionPane.showConfirmDialog(null, "Is your name correct? " + cancelPatinet);
                if (option == JOptionPane.YES_OPTION) {
                    patientsList.remove(i);
                    System.out.println("Patient " + id + " is removed");
                    break;
                }
            }
            System.out.println("No result");
        }
    }

    public String nextPatient() {
        if (patientsList.isEmpty()) {
            return "There is no patient in the queue";
        }
        String firstInQueue = patientsList.get(0).getName();
        patientsList.remove(0);
        return firstInQueue;
    }


    public ArrayList<Patient> showQueue() {
        return patientsList;
    }
}


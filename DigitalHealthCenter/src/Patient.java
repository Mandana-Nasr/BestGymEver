public class Patient {
    String name;
    int nationalId;


    public Patient(String name, int nationalId) {
       this.name = name;
       this.nationalId = nationalId;
    }

    public String getName() {
        return name;
    }

    public int getNationalId() {
        return nationalId;
    }

}

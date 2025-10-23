import java.util.ArrayList;

public class BilÄgare extends Person {

    private ArrayList<Bil> bilar;

    public BilÄgare(String firstName, String adress, int age) {
        super(firstName, adress, age);
        bilar = new ArrayList<>();
    }


    public void köpBil(Bil bil) {
      bilar.add(bil);
    }

    public void säljBil(Bil bil) {
        bilar.remove(bil);
    }

    public ArrayList<Bil> getBilar() {
        return bilar;
    }

    public String toString() {
        String resultat = super.toString() + "\nÄger följande bilar:\n";
        for (Bil bil : bilar) {
            resultat += " - " + bil.getMärke() + " " + bil.getModell() + " (" + bil.getRegNummer() + ")\n";
        }
        return resultat;
    }
}

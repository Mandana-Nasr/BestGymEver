public class Bil {
    private String regNummer;
    private String modell;
    private String märke;
    private BilÄgare bilOwner;

    public Bil(String regNummer, String modell, String märke, BilÄgare bilOwner) {
        this.regNummer = regNummer;
        this.modell = modell;
        this.märke=märke;
        this.bilOwner = bilOwner;
    }


    public void bytÄgare(BilÄgare nyÄgare){
        if(bilOwner != null) {
            bilOwner.säljBil(this);
        }

        bilOwner = nyÄgare;
        nyÄgare.köpBil(this);
        System.out.println("Bilen med regnummer:"+ regNummer+" har nu bytt ägare till: "+ nyÄgare);

    }

    public String getRegNummer() {
        return regNummer;
    }

    public String getModell() {
        return modell;
    }

    public String getMärke() {
        return märke;
    }

    public BilÄgare getBilOwner() {
        return bilOwner;
    }


}

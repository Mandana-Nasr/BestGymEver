public class Test {
    public static void main(String[] args) {

        BilÄgare per1=new BilÄgare("Anna", "Borläne", 18);
        BilÄgare per2=new BilÄgare("Erik", "Uppsala", 33);
        Bil bil1 =new Bil("ABC","XC60","Volvo",per1);
        Bil bil2 =new Bil("CON","V60","Ford",per2);
        Bil bil3=new Bil("DFS","ghashgai","Nissan",per1);

        per1.köpBil(bil1);
        per1.köpBil(bil3);
        per2.köpBil(bil2);
        bil1.bytÄgare(per2);
        System.out.println(per1);

    }
}

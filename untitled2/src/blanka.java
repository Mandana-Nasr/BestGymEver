import javax.swing.*;

public class blanka {
    public static void main(String[] args) {
//        int sum=0;

//        String Text= JOptionPane.showInputDialog("Enter your text");
//
//        for(int i=0;i<=Text.length()-1;i++){
//            if(Text.charAt(i)==' ') {
//                sum = sum + 1; //sum+=1;
//            }
//        }
//        System.out.println(sum);


        int kapital=1000;
        double rate;
        double earning, years=0;

        rate= Double.parseDouble(JOptionPane.showInputDialog("Please enter a rate in procent"));
        years=Integer.parseInt(JOptionPane.showInputDialog("How many years wolud you like to investigate?"));

        for (int i=1;i<=years;i++) {
            earning =kapital * Math.pow((1 + rate), i);
            System.out.println("Earning in "+ i +" years is: " + String.format("%.2f", earning));
        }

    }

}

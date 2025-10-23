import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Random;
import java.util.Scanner;

public class Main {
    /**
     * Den är ett test bara
     *
     * @param args
     */
    public static void main(String[] args) {

//        String genomsnittSamtalMinutText=JOptionPane.showInputDialog("Please insert the avrage of your call in minut:" );
//        int genomsnittSamtalMinutInt=Integer.parseInt(genomsnittSamtalMinutText);
//
//        String costPerMinText=JOptionPane.showInputDialog("Please insert the cost per minute:" );
//        int costPerMimInt=Integer.parseInt(costPerMinText);
//
//        int cost=genomsnittSamtalMinutInt*costPerMimInt;
//        JOptionPane.showMessageDialog(null, "The cost per minute is: "+String.valueOf(cost));


//        String prisInklMoms = JOptionPane.showInputDialog("Vänligen knäppa in varans pris inklusive moms?");
//        double prisInklusiveMomsDouble=Double.parseDouble(prisInklMoms);
//
//        int momsInProcent=Integer.parseInt(JOptionPane.showInputDialog("Hur mycket betalas skatt in procent?"));
//
//        double moms= prisInklusiveMomsDouble*momsInProcent/100;
//        System.out.println(moms);
//
//        double prisExk=prisInklusiveMomsDouble-moms;
//        System.out.println(prisExk);
//
//        JOptionPane.showMessageDialog(null, "Varans pris utan moms: "+prisExk+"\nMoms: "+moms);


//        Random rand = new Random();
//        System.out.println(rand.nextInt(6)+1);
//
//        System.out.println(Math.floor(Math.random()*6)+1);

        Scanner input =new Scanner(System.in);

//        double a, b;
//
//        a= Double.parseDouble(input.nextLine());
//        b= Double.parseDouble(input.nextLine());
//
//        double aSide= Math.pow(a,2);
//        double bSide= Math.pow(b,2);
//        double cSide= aSide+bSide;
//
//        System.out.println(Math.sqrt(cSide));
//
//        System.out.println(Math.hypot(a,b));

//        int time=20;
//        System.out.println((time<18)?"Good day.":"Good evening");

//        int number = 2;
//        String result = "Jämna tal:";
//        while (number <= 10 ) {
//            result = result + " " + number;
//            number = number + 2;
//        }
//        System.out.println(result);


//        int option;
//        do {
//            String invarde=JOptionPane.showInputDialog("Skriv värde:");
//            option=JOptionPane.showConfirmDialog(null,"ny beräkning?");
//        }while (option==JOptionPane.YES_OPTION);

//        String input1=JOptionPane.showInputDialog("write a sentence:");
//        int space=0;
//        for(int i=0;i<input1.length();i++){
//            if(input1.charAt(i)== ' '){
//                space+=1;
//            }
//        }
//        System.out.println(space);

//        int kapital=1000;
//        double rate;
//        double earning, years=0;
//
//        rate= Double.parseDouble(JOptionPane.showInputDialog("Please enter a rate in procent"));
//        years=Integer.parseInt(JOptionPane.showInputDialog("How many years wolud you like to investigate?"));
//        for (int i=1;i<=years;i++) {
//            earning =kapital * Math.pow((1 + rate), i);
//            System.out.println("Earning in "+ i +" years is: " + String.format("%.2f", earning));
//            System.out.printf("%d\t%.2f kr%n", i, earning);
//        }






//        String firstName;
//        firstName = JOptionPane.showInputDialog("What's your name?");
//        JOptionPane.showMessageDialog(null, "Welcome " + firstName);
//
//
//        JOptionPane.showMessageDialog(null, "längden på " + firstName+" är: "+firstName.length());
//        System.out.println(firstName.toLowerCase());
//        String helloWorld = "  Hello      World!  ";
//        int langd= helloWorld.length();
//        char lastWord= helloWorld.charAt(langd-1);
//
//        System.out.println(lastWord);
//        System.out.println(helloWorld.lastIndexOf('o'));
//        System.out.println(helloWorld.indexOf('o'));
//        System.out.println(helloWorld.contains("Wo"));
//        System.out.println(helloWorld.replace("llo","LLO"));
//        helloWorld=helloWorld.trim();
//        System.out.println(helloWorld);

//        String helloWorld= "Hello World";
//        int spaceIndex= helloWorld.indexOf(" ");
//        String fistWord= helloWorld.substring(0, spaceIndex);
//        String secondWord= helloWorld.substring(spaceIndex+1);
//        System.out.println(fistWord);
//        System.out.println(secondWord);

//        String calender= Calendar.getInstance().getTime().toString();
//        System.out.println(calender);
//
//        LocalDateTime today=LocalDateTime.now();
//        System.out.println(today);
//
//        DateTimeFormatter dayFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
//        System.out.println(dayFormat.format(today));

//        byte testByte;
//        testByte = Byte.MIN_VALUE;
//        System.out.println(testByte);
//        System.out.println(Byte.MAX_VALUE);

        // Omvandling av en flyttalslitteral till stränglitteral
//        double price = 99.90;
//        //Same but in three ways
//
//        String txt = String.valueOf(price);
//        System.out.println(txt);
//
//        System.out.println(Double.toString(price));
//
//        String txt2=price+"";
//        System.out.println(txt2);








    }


}

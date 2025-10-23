package Sprit2.övning3;

import java.util.Scanner;

public class Huvudprogram {
    public Huvudprogram() {
    }

    public void run(){
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Enter your text");
            String text = sc.nextLine();
            System.out.println("Du skrev: ");
            System.out.println(text);
        }while (true);

    }

    public static void main(String[] args) {
        Huvudprogram hv=new Huvudprogram();
        hv.run();

    }
}



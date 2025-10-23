import javax.swing.*;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class input {
    public static void main(String[] args) throws IOException {
//        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
//        int sum=0;
//        while (true){
//            String txt=br.readLine();
//            if (txt==null){
//                break;
//            }
//            sum+=Integer.parseInt(txt);
//        }
//        System.out.println("The sum is: " + sum);

//        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
//        int number;
//        int max=0;
//        while (true) {
//            String line = br.readLine();
//            if (line.equals("")) {
//                break;
//            }
//            number = Integer.parseInt(line);
//            if (number > max) {
//                max = number;
//            }
//
//        }
//            System.out.println(max);

//       String input= JOptionPane.showInputDialog("heltal");
//       Scanner scan=new Scanner(input);
//       int sum=0;
//       while(scan.hasNextInt()){
//           sum+= scan.nextInt();
//       }
//        System.out.println(sum);
        try {
            double salary = 0.01;

            int day = 1;
            while (salary <= 10_000_000) {
                day++;
                salary = salary * 2;

            }
        }catch (IOException)
            System.out.println(day);
        }
    }



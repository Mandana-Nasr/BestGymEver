import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {

     public static void  main(String args[]) {
         Scanner sc = new Scanner(System.in);
         int choice;
         ArrayList<String> uppgiftList = new ArrayList();
         do {
             System.out.println("===Att göra lista===");
             System.out.println("1. Add uppgift");
             System.out.println("2. Visa uppgift");
             System.out.println("3. Ta bort uppgift");
             System.out.println("4. Avsluta");
             System.out.println("Välj ett alternativ: ");
             choice = sc.nextInt();
             sc.nextLine();

             switch (choice) {
                 case 1: {
                     System.out.println("Skriv en uppgift");
                     uppgiftList.add(sc.nextLine());
                     break;
                 }
                 case 2: {
                     System.out.println("Dina uppgifter:");
                     for (int i = 0; i < uppgiftList.size(); i++) {
                         System.out.println((i+1)+ ": " + uppgiftList.get(i));
                     }
                     break;
                 }
                 case 3: {
                     System.out.println("Ange number på den uppgift du vill ta bort!");
                     int number = sc.nextInt();
                     sc.nextLine();
                     uppgiftList.remove(number-1);
                     break;

                 }
                 case 4: {
                     System.out.println("BYE-BYE");
                     break;
                 }
             }

         } while (choice!=4);

     }
}

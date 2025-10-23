import javax.swing.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Main {
        public static void main(String[] args) {
            Dice.creatFile();
            int[] randomArray=Dice.creatArray();
            int[] statisticsArray=Dice.analyseArray(randomArray);
            try {
                PrintWriter writeInFile = new PrintWriter(new BufferedWriter(new FileWriter("AnalysNumber.txt")));
                for (int i = 0; i < 6; i++) {
                    System.out.println("Number of " + (i + 1) + "s: " + statisticsArray[i]);
                }
                System.out.println("The result is saved on AnalysNumber.txt");
                writeInFile.println("Number of ones: " + statisticsArray[0]);
                writeInFile.println("Number of twos: " + statisticsArray[1]);
                writeInFile.println("Number of threes: " + statisticsArray[2]);
                writeInFile.println("Number of fours: " + statisticsArray[3]);
                writeInFile.println("Number of fives: " + statisticsArray[4]);
                writeInFile.println("Number of sixes: " + statisticsArray[5]);
                writeInFile.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            String fileName=JOptionPane.showInputDialog("Please enter the file name");
            int countCharacters= FileAnalyzer.countCharacters(fileName);
            System.out.println("Number of characters in the file: " + countCharacters);

        }
}

/*
Jag gillar uppgiften, det var lättare med jämför med föregående uppgift 😀

ChatGPT gillar min kod och ge mig små förbättringsförslag:
- Stavning av metodnamn 😅
- Lite renare hantering i createArray()
Du lägger till varje rad i en String line += nyline;. Det funkar, men kan bli ineffektivt om filen är stor.
- Kommentar (valfritt men trevligt)
*/
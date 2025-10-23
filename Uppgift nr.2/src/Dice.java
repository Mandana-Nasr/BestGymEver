import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class Dice {

    public static void creatFile() {
        Random rand = new Random();
        try {
            PrintWriter creatFileIn = new PrintWriter(new BufferedWriter(new FileWriter("randomNumber.txt")));
            for (int i = 1; i <= 1000; i++) {
                creatFileIn.print(rand.nextInt(6) + 1);
                creatFileIn.print(' ');
            }
            creatFileIn.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int[] creatArray() {
        int[] array = new int[1000];
        String line="";
        try {
            BufferedReader fileReader = new BufferedReader(new FileReader("randomNumber.txt"));

            String nyline;
            while ((nyline = fileReader.readLine()) != null) {
                line += nyline;
            }
            String[] lineToArray = line.split(" ");
            for (int i = 0; i < lineToArray.length; i++) {
                array[i] = Integer.parseInt(lineToArray[i]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return array;

        //Annan och enklare lösning
//        try{
//            Scanner fileReader=new Scanner(new File("randomNumber.txt"));
//            for(int i=0;i<1000;i++){
//                array[i]=fileReader.nextInt();
//            }
//
//        }catch (FileNotFoundException e){
//            e.getMessage();
//        }catch (Exception e){
//            e.getMessage();
//        }
    }

    public static int[] analyseArray(int[] randomArray) {
        int[] countRandNumber=new int[6];
        for(int i=0;i<randomArray.length;i++){
            switch (randomArray[i]){
                case 1: countRandNumber[0]++;
                    break;
                case 2: countRandNumber[1]++;
                    break;
                case 3: countRandNumber[2]++;
                    break;
                case 4: countRandNumber[3]++;
                    break;
                case 5: countRandNumber[4]++;
                    break;
                case 6: countRandNumber[5]++;
                    break;
            }
        }
        return countRandNumber;
    }
}

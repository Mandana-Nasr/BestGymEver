import org.w3c.dom.ls.LSOutput;

import java.util.Random;
import java.util.Scanner;

public class DiceGame {

    public static void rollDice() {
        int gamerOnePoints = 0;
        int gamerTwoPoints = 0;
        boolean isPlayerOne = true;
        int rand;
        Scanner enter = new Scanner(System.in);
        char[] diceCharacters = {0x2680, 0x2681, 0x2682, 0x2683, 0x2684, 0x2685,};
        while (gamerOnePoints < 30 && gamerTwoPoints < 30) {
            if (isPlayerOne) {
                System.out.println("It's yourn turn gamer one! Press Enter");
                enter.nextLine();

                boolean extraTurn;
                do {
                    extraTurn = false;

                    rand = (int) ((Math.random() * 6) + 1);
                    switch (rand) {
                        case 1: {
                            System.out.println(diceCharacters[0]);
                            System.out.println("Du slog 1!");
                            gamerOnePoints = gamerOnePoints + 1;
//                            isPlayerOne = false;
                            break;
                        }
                        case 2: {
                            System.out.println(diceCharacters[1]);
                            System.out.println("Du slog 2!");
                            gamerOnePoints = gamerOnePoints + 2;
//                            isPlayerOne = false;
                            break;
                        }
                        case 3: {
                            System.out.println(diceCharacters[2]);
                            System.out.println("Du slog 3!");
                            gamerOnePoints = gamerOnePoints + 3;
//                            isPlayerOne = false;
                            break;
                        }
                        case 4: {
                            System.out.println(diceCharacters[3]);
                            System.out.println("Du slog 4!");
                            gamerOnePoints = gamerOnePoints + 4;
//                            isPlayerOne = false;
                            break;
                        }
                        case 5: {
                            System.out.println(diceCharacters[4]);
                            System.out.println("Du slog 5!");
                            gamerOnePoints = gamerOnePoints + 5;
//                            isPlayerOne = false;
                            break;
                        }
                        case 6: {
                            System.out.println(diceCharacters[5]);
                            System.out.println("Du slog 6!");
                            gamerOnePoints = gamerOnePoints + 6;
                            System.out.println("WOW, du får en till chans att slå! Press enter");
//                            isPlayerOne = false;
                            extraTurn = true;
//                        System.out.println("Du får en till chans att slå tärning! Press enter");
//                        enter.nextLine();
//                        rand = (int) ((Math.random() * 6) + 1);
                            break;

                        }
                    }
                    if (rand != 6) {
                        isPlayerOne = false;

                    }


                } while (extraTurn);
            } else {
                System.out.println("It's yourn turn gamer two! Press Enter");
                enter.nextLine();
                boolean extraTurn;
                do {
                    extraTurn = false;


                    rand = (int) ((Math.random() * 6) + 1);
                    switch (rand) {
                        case 1: {
                            System.out.println(diceCharacters[0]);
                            System.out.println("Du slog 1!");
                            gamerTwoPoints = gamerTwoPoints + 1;
//                            isPlayerOne = true;
                            break;
                        }
                        case 2: {
                            System.out.println(diceCharacters[1]);
                            System.out.println("Du slog 2!");
                            gamerTwoPoints = gamerTwoPoints + 2;
//                            isPlayerOne = true;
                            break;
                        }
                        case 3: {
                            System.out.println(diceCharacters[2]);
                            System.out.println("Du slog 3!");
                            gamerTwoPoints = gamerTwoPoints + 3;
//                            isPlayerOne = true;
                            break;
                        }
                        case 4: {
                            System.out.println(diceCharacters[3]);
                            System.out.println("Du slog 4!");
                            gamerTwoPoints = gamerTwoPoints + 4;
//                            isPlayerOne = true;
                            break;
                        }
                        case 5: {
                            System.out.println(diceCharacters[4]);
                            System.out.println("Du slog 5!");
                            gamerTwoPoints = gamerTwoPoints + 5;
//                            isPlayerOne = true;
                            break;
                        }
                        case 6: {
                            System.out.println(diceCharacters[5]);
                            System.out.println("Du slog 6!");
                            gamerTwoPoints = gamerTwoPoints + 6;
                            System.out.println("WOW, du får en till chans att slå! Press enter");

                            enter.nextLine();
                            extraTurn = true;
                            break;

                        }

                    }
                    if (rand != 6) {
                        isPlayerOne = true;
                    }
                } while (extraTurn);


            }
            System.out.println(" ");
            System.out.println("Result:\nGamerOne: " + gamerOnePoints + " GamerTwo: " + gamerTwoPoints);
        }

        if (gamerOnePoints >= 30) {
            System.out.println("Player one wins!");
        } else {
            System.out.println("Player two wins!");
        }


    }


    public static void main(String[] args) {
        System.out.println("========DiceGame========");
        rollDice();
    }
}



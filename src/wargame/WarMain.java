package wargame;

import java.util.Scanner;

public class WarMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the War card game!");

        boolean playAgain = true;

        while (playAgain) {

            System.out.print("Enter name for Player 1: ");
            String p1Name = sc.nextLine();

            System.out.print("Enter name for Player 2: ");
            String p2Name = sc.nextLine();

            System.out.print("How many rounds do you want to play? ");
            int maxRounds = sc.nextInt();
            sc.nextLine(); 
            WarGame game = new WarGame("War", p1Name, p2Name, maxRounds);
            game.play();

            System.out.print("Do you want to play again? (y/n): ");
            String answer = sc.nextLine().trim().toLowerCase();

            if (!answer.startsWith("y")) {
                playAgain = false;
                System.out.println("Game over. Thanks for playing!");
            } else {
                System.out.println("Starting a new game...\n");
            }
        }

        sc.close();
    }
}


package com.mycompany.rokpaper;

import java.util.Scanner;
import java.util.Random;

public class Rokpaper {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"Scissors", "Rock", "Paper"};

        String play = "yes";

        while (play.equalsIgnoreCase("yes")) {

            System.out.println("\nROCK PAPER SCISSORS");
            System.out.println("0 - Scissors");
            System.out.println("1 - Rock");
            System.out.println("2 - Paper");
            System.out.println("3 - Exit");

            System.out.print("Enter choice: ");
            int user = input.nextInt();

            if (user == 3) {
                System.out.println("Goodbye!");
                System.exit(0);
            }

            if (user < 0 || user > 2) {
                System.out.println("Invalid choice!");
            } else {

                int computer = random.nextInt(3);

                System.out.println("You: " + choices[user]);
                System.out.println("Computer: " + choices[computer]);

                winner(user, computer);
            }

            System.out.print("Play again? yes/no: ");
            play = input.next();
        }

        input.close();
    }

    public static void winner(int user, int computer) {

        if (user == computer) {
            System.out.println("Draw!");

        } else if ((user == 0 && computer == 2) ||
                   (user == 1 && computer == 0) ||
                   (user == 2 && computer == 1)) {

            System.out.println("You win!");

        } else {
            System.out.println("Computer wins!");
        }
    }

    public static void rules() {

        String[] gameRules = {
            "Scissors beats Paper",
            "Rock beats Scissors",
            "Paper beats Rock"
        };

        for (int i = 0; i < gameRules.length; i++) {
            System.out.println(gameRules[i]);
        }
    }
}
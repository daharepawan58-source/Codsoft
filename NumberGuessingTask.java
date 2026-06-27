import java.util.Scanner;
public class NumberGuessingTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;
        String play;
        do {
            int secretNum = (int)(Math.random() * 100) + 1;
            int attempts = 0;
            int maxattempts = 7;
            boolean guessed = false;
            System.out.println("\n*** Number Guessing Game ***");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxattempts + " attempts");
            while (attempts < maxattempts) {
                System.out.print("enter your guess: ");
                int userNumber = sc.nextInt();
                attempts++;
                if (userNumber == secretNum) {
                    System.out.println("Congratulation... You guessed the number");
                    guessed = true;
                    score++;
                    break;
                } 
                else if (userNumber > secretNum) {
                    System.out.println("your guess number is too high");
                } 
                else {
                    System.out.println("your guess number is too low");
                }
                System.out.println("attempts left: " + (maxattempts - attempts));
            }
            if (!guessed) {
                System.out.println("you couldn't guess the number. The correct number is: " + secretNum);
            }
            System.out.println("current Score: " + score);
            System.out.print("do you want to play again? (yes/no): ");
            play = sc.next();
        } while (play.equalsIgnoreCase("yes"));
        System.out.println("game finished. Final Score: " + score);
        sc.close();
    }
}
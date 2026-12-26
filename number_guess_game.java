import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int SecretNum = random.nextInt(100)+1;
int NumberOfAttempts;
int n ;
do {
    System.out.println("----------------------------------");
    System.out.println(" Welcome to Number Guessing Game ");
    System.out.println("----------------------------------");
    System.out.println(" Select The difficulty Level ");
    System.out.println(" 1. Easy-(7 Attempts )");
    System.out.println(" 2. Medium-(5 Attempts )");
    System.out.println(" 3. Hard-( 3 Attempts )");
    String DifficultyLevel = sc.next().toLowerCase();

    NumberOfAttempts =  switch (DifficultyLevel)
    {
        case "easy" -> NumberOfAttempts= 7;
        case "medium" -> NumberOfAttempts = 5;
        case "hard" -> NumberOfAttempts = 3;
        default ->
        {
            System.out.println(" Invalid choice Try again ");
            yield -1;
        }



    };

    System.out.println(" You have " + NumberOfAttempts + " Attempts To Guess   ");



    while (NumberOfAttempts > 0) {
        System.out.println(" Enter the Guess number (1-100): ");
        int guess = sc.nextInt();

        if (guess < 1 || guess > 100) {
            System.out.println(" Invalid Number Please  select between 1-100");
            continue;
        }

        if (guess == SecretNum) {
            System.out.println(" you have guessed the correct num ");
            System.out.println(" *** You Won *** ");

            break;


        } else {
            if (guess < SecretNum) {
                System.out.println(" Entered number is lower than secret number");
            } else {
                System.out.println(" Entered number is higher   than secret number");
            }


            NumberOfAttempts--;


        }
        System.out.println(" You have " + NumberOfAttempts + " Attempts left with");


        if (NumberOfAttempts == 0) {
            System.out.println(" You have lost the Game ");
            System.out.println(" The correct Number was " + SecretNum);
        }

    }
    System.out.println(" would u like to continue ");
     n = sc.nextInt();
}


while (n==1);
    System.out.println(" thanks for playing again");


        }



    }





import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Boolean toQuit = false;
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        while (!toQuit) {
            // initiate game
            int gameTarget = (int) (Math.random() * 101);
            boolean hasWon = false;
            String difficulty = "";
            int leftChance = 0;
            int gameLevel = 0;
            int guessCount = 0;

            Display.printWelcome();
            System.out.print("Enter your choice: ");
            gameLevel = scanner.nextInt();

            switch (gameLevel) {
                case 1:
                    leftChance = 10;
                    difficulty = "Easy";
                    break;
                case 2:
                    leftChance = 5;
                    difficulty = "Medium";
                    break;
                case 3:
                    leftChance = 3;
                    difficulty = "Hard";
                    break;
                default:
                    continue;
            }

            // game start
            Display.printGameStart(difficulty);
            while (!hasWon && leftChance > 0) {
                guessCount += 1;
                leftChance -= 1;
                Display.promptGuess();
                
                int userGuess = scanner.nextInt();

                if (userGuess == gameTarget) {
                    hasWon = true;
                } else if (userGuess > gameTarget) {
                    Display.printLess(userGuess);
                } else {
                    Display.printMore(userGuess);
                }
            }
            // game end
            Display.printGameRes(hasWon, guessCount, gameTarget);

            // ask if to continue
            Display.printIfToContinue();
            scanner.nextLine(); // clear buffer
            String userChoice = scanner.nextLine();
            toQuit = !(userChoice.toLowerCase().contains("y"));
        }
        scanner.close();
    }
}
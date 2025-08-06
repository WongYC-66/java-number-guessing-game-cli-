public class Display {
    public static void printWelcome() {
        String text = """
                Welcome to the Number Guessing Game!
                I'm thinking of a number between 1 and 100.
                You have 5 chances to guess the correct number.

                Please select the difficulty level:
                1. Easy (10 chances)
                2. Medium (5 chances)
                3. Hard (3 chances)
                """;
        System.out.println(text);
    }

    public static void printGameStart(String difficulty) {
        // game start
        System.out.println(String.format("Great! You have selected the %s difficulty level.", difficulty));
        System.out.println("Let's start the game!");
    }

    public static void printGameRes(boolean hasWon, int guessCount, int gameTarget) {
        String resMsg = hasWon
                ? String.format("Congratulations! You guessed the correct number in %s attempts.", guessCount)
                : String.format("You lose! Couldn't guess %s in %s attempts.", gameTarget, guessCount);
        System.out.println(resMsg);
    }

    public static void printMore(int userGuess) {
        System.out.println(String.format("Incorrect! The number is greater than %s.", userGuess));
    }

    public static void printLess(int userGuess) {
        System.out.println(String.format("Incorrect! The number is lesser than %s.", userGuess));
    }

    public static void printIfToContinue() {
        System.out.println();
        System.out.println("Enter Y for 1 more round");
        System.out.print("Enter your choice: ");
    }

    public static void promptGuess(){
        System.out.println();
        System.out.print("Enter your guess : ");
    }
}

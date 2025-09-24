import java.util.Random;
import java.util.Scanner;

public class Roller {

    private final Scanner scanner = new Scanner(System.in);
    private final Random r = new Random();

    public int getNum() {

        while (true) {
            System.out.print("How many times you want to roll the dice? ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            return scanner.nextInt();
        }
    }
    public int rollDice() {
        return r.nextInt(6);
    }
}

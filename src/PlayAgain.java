import java.util.Scanner;

public class PlayAgain {
    private final Scanner scanner = new Scanner(System.in);

    public boolean again() {
        while (true) {
            System.out.print("Do you want to roll again?(Y/N): ");
            if(!scanner.hasNext()) {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            String res = scanner.next().trim().toLowerCase();
            boolean yes = res.equals("y");
            boolean no = res.equals(("n"));
            if (!yes && !no) {
                System.out.println("Enter Y/y or N/n");
                continue;
            }
            return yes;
        }
    }
}

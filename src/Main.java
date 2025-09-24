//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Roller roller = new Roller();
        PlayAgain play = new PlayAgain();

        do {
            int howMany = roller.getNum();
            int i;
            for (i = 0; i < howMany; i++) {
                int randNum = roller.rollDice();
                System.out.printf("Throw %d is %d%n", i+1, randNum);
            }
        } while (play.again());
    }
}
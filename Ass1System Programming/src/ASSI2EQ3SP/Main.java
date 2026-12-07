package ASSI2EQ3SP;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1 - Two independent players");
        System.out.println("2 - You against an independent player");
        System.out.print("Choose version: ");
        int choice = scanner.nextInt();

        Game game = (choice == 2) ? new UserGame(scanner) : new SelfGame();
        game.play();
    }
}

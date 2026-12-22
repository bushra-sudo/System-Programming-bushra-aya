package _2_3assig;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GamePlay game = new GamePlay();
        Gamer player1 = new Gamer(game); // Thread-0
        Gamer player2 = new Gamer(game); // Thread-1
        Judge judge = new Judge(game);

        judge.start();
        player1.start();
        player2.start();

        player1.join();
        player2.join();
        judge.interrupt(); // המשחק נגמר, עוצרים את השופט

        if (player1.getScore() > player2.getScore()) {
            System.out.println("player 1 wins");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("player 2 wins");
        } else {
            System.out.println("tie");
        }
    }
}

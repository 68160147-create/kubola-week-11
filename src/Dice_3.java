public class Dice_3 {
    private int score;

    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    public int getScore() {
        return score;
    }
}
    class GameSeven_3 {
    private Dice_3 d1;
    private Dice_3 d2;
    private int total;

    public GameSeven_3() {
        d1 = new Dice_3();
        d2 = new Dice_3();
    }

    public void play() {
        d1.roll();
        d2.roll();

        System.out.println(d1.getScore() + " " + d2.getScore());

        total = d1.getScore() + d2.getScore();

        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");

    }
}
    class TestGameSeven_1 {


    public static void main(String[] args) {
        GameSeven_3 g;
        g = new GameSeven_3();
        g.play();
    }
}


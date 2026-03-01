public class Dice_4 {
    private int score;

    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    public int getScore() {
        return score;
    }
}
    class GameSeven_4 {
    private Dice_4 d1;
    private Dice_4 d2;
    private int total;

    public GameSeven_4() {
        d1 = new Dice_4();
        d2 = new Dice_4();
    }

    public void play() {
        rollDices();

        showDiceScore();

        addDiceScore();


        showGameResult();
    }
    private void rollDices() {
        d1.roll();
        d2.roll();
    }
    private void showDiceScore() {
        System.out.println(d1.getScore() + " " + d2.getScore());
    }
    private void addDiceScore() {
        total = d1.getScore() + d2.getScore();
    }
    private void showGameResult() {
        if (total == 7)
            System.out.println("You win.");
        else
            System.out.println("You lose.");
    }
}

    class TestGameSeven_2 {
    public static void main(String[] args) {
        GameSeven_4 g;
        g = new GameSeven_4();
        g.play();
    }
}


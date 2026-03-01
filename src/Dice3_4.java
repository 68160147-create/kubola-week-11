class Dice3_4 {
    private int score;

    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    public int getScore() {
        return score;
    }
}
    class ThreeDiceGame_2 {
    private Dice3_4 d1, d2, d3;
    private boolean isWinner;

    public ThreeDiceGame_2() {
        d1 = new Dice3_4();
        d2 = new Dice3_4();
        d3 = new Dice3_4();
    }

    public void play() {
        rollAllDices();
        showDiceScores();
        evaluateGame();
        showGameResult();
    }

    private void rollAllDices() {
        d1.roll();
        d2.roll();
        d3.roll();
    }

    private void showDiceScores() {
        System.out.println("Dice: " + d1.getScore() + ", " +
                d2.getScore() + ", " + d3.getScore());
    }

    private void evaluateGame() {
        int s1 = d1.getScore();
        int s2 = d2.getScore();
        int s3 = d3.getScore();

        boolean allSame = (s1 == s2 && s2 == s3);
        boolean allOdd  = (s1 % 2 != 0 && s2 % 2 != 0 && s3 % 2 != 0);
        boolean allEven = (s1 % 2 == 0 && s2 % 2 == 0 && s3 % 2 == 0);

        isWinner = (allSame || allOdd || allEven);
    }

    private void showGameResult() {
        if (isWinner) {
            System.out.println("Result: You win.");
        } else {
            System.out.println("Result: You lose.");
        }
    }
}
    class TestThreeDice_2 {
    public static void main(String[] args) {
        ThreeDiceGame_2 game = new ThreeDiceGame_2();
        game.play();
    }
}
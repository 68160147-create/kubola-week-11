class Dice3_3 {
    private int score;

    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    public int getScore() {
        return score;
    }
}
    class ThreeDiceGame_1 {
    private Dice3_3 d1;
    private Dice3_3 d2;
    private Dice3_3 d3;

    public ThreeDiceGame_1() {
        d1 = new Dice3_3();
        d2 = new Dice3_3();
        d3 = new Dice3_3();
    }

    public void play() {
        d1.roll();
        d2.roll();
        d3.roll();

        int s1 = d1.getScore();
        int s2 = d2.getScore();
        int s3 = d3.getScore();

        System.out.println("Result: " + s1 + " " + s2 + " " + s3);

        if (checkWin(s1, s2, s3)) {
            System.out.println("You win.");
        } else {
            System.out.println("You lose.");
        }
    }

    private boolean checkWin(int s1, int s2, int s3) {
        boolean isAllSame = (s1 == s2 && s2 == s3);
        boolean isAllOdd  = (s1 % 2 != 0 && s2 % 2 != 0 && s3 % 2 != 0);
        boolean isAllEven = (s1 % 2 == 0 && s2 % 2 == 0 && s3 % 2 == 0);

        return isAllSame || isAllOdd || isAllEven;
    }
}

    class TestThreeDice_1 {
    public static void main(String[] args) {
        ThreeDiceGame_1 game = new ThreeDiceGame_1();
        game.play(); // สั่งเล่นเกม
    }
}
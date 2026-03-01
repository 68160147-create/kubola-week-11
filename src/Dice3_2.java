class Dice3_2 {
    private int score;

    public void roll() {
        score = (int)(Math.random() * 6) + 1;
    }

    public int getScore() {
        return score;
    }
}

    class ThreeDice_2 {

    public static void main(String[] args) {
        Dice3_2 d1, d2, d3;

        d1 = new Dice3_2();
        d2 = new Dice3_2();
        d3 = new Dice3_2();

        d1.roll();
        d2.roll();
        d3.roll();

        System.out.println(d1.getScore() + " " + d2.getScore() + " " + d3.getScore());

        int s1 = d1.getScore();
        int s2 = d2.getScore();
        int s3 = d3.getScore();

        boolean isAllSame = (s1 == s2 && s2 == s3);
        boolean isAllOdd  = (s1 % 2 != 0 && s2 % 2 != 0 && s3 % 2 != 0);
        boolean isAllEven = (s1 % 2 == 0 && s2 % 2 == 0 && s3 % 2 == 0);

        if (isAllSame || isAllOdd || isAllEven) {
            System.out.println("You win.");
        } else {
            System.out.println("You lose.");
        }
    }
}
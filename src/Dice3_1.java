class Dice3_1 {
    int score;
}

    class ThreeDice_1 {
    public static void main(String[] args) {
        Dice3_1 d1, d2, d3;

        d1 = new Dice3_1();
        d2 = new Dice3_1();
        d3 = new Dice3_1();

        d1.score = (int)(Math.random() * 6) + 1;
        d2.score = (int)(Math.random() * 6) + 1;
        d3.score = (int)(Math.random() * 6) + 1;

        System.out.println(d1.score + " " + d2.score + " " + d3.score);

        boolean isAllSame = (d1.score == d2.score && d2.score == d3.score);

        boolean isAllOdd = (d1.score % 2 != 0 && d2.score % 2 != 0 && d3.score % 2 != 0);

        boolean isAllEven = (d1.score % 2 == 0 && d2.score % 2 == 0 && d3.score % 2 == 0);

        if (isAllSame || isAllOdd || isAllEven) {
            System.out.println("You win.");
        } else {
            System.out.println("You lose.");
        }
    }
}
public class TestBottle_2 {
    public static void main(String[] args) {
        Bottle b1 = new Bottle(3, 0);
        Bottle b2 = new Bottle(5, 0);

        System.out.println("------------ Start -----------");
        b1.showInfo();
        b2.showInfo();

        b2.filled();
        System.out.println("---- Step 1: Fill bottle 5L ----");
        b1.showInfo();
        b2.showInfo();

        b2.pourUntilFull(b1);
        System.out.println("---- Step 2: Pour 5L into 3L until full ----");
        b1.showInfo();
        b2.showInfo();

        System.out.println("------------------------------");
        System.out.println("Result: Bottle b2 now has 2 litres!");
    }
}
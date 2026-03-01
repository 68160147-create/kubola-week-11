public class TestBottle_3 {
    public static void main(String[] args) {
        Bottle b1 = new Bottle(3, 0);
        Bottle b2 = new Bottle(5, 0);

        System.out.println("------------ Start -----------");
        b1.showInfo();
        b2.showInfo();

        b1.filled();
        System.out.println("---- Step 1: Fill bottle 3L ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourAll(b2);
        System.out.println("---- Step 2: Pour 3L all into 5L ----");
        b1.showInfo();
        b2.showInfo();

        b1.filled();
        System.out.println("---- Step 3: Fill bottle 3L again ----");
        b1.showInfo();
        b2.showInfo();

        b1.pourUntilFull(b2);
        System.out.println("---- Step 4: Pour 3L into 5L until full ----");
        b1.showInfo();
        b2.showInfo();

        System.out.println("------------------------------");
        System.out.println("Result: Bottle b1 (3L) now contains exactly 1 litre!");
    }
}
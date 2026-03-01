// คลาส Bottle (ห้ามใส่ public ถ้าอยู่ในไฟล์เดียวกับ TestBottle_1)
class Bottle {
    int capacity;
    int waterVolume;

    public Bottle(int capacity, int waterVolume) {
        this.capacity = capacity;
        this.waterVolume = waterVolume;
    }

    public void filled() {
        waterVolume = capacity;
    }

    public void pourAll(Bottle b) {
        b.addWaterVolume(this.waterVolume);
        this.waterVolume = 0;
    }

    public void pourAll() {
        this.waterVolume = 0;
    }

    private void addWaterVolume(int wv) {
        this.waterVolume = this.waterVolume + wv;
    }

    public void pourUntilFull(Bottle b) {
        int spaceLeft = b.capacity - b.waterVolume;
        if (this.waterVolume >= spaceLeft) {
            this.waterVolume -= spaceLeft;
            b.waterVolume = b.capacity;
        } else {
            b.waterVolume += this.waterVolume;
            this.waterVolume = 0;
        }
    }

    public void showInfo() {
        System.out.println("Bottle: " + capacity + " litre, Water: " + waterVolume + " litre.");
    }
}

public class TestBottle_1 {
    public static void main(String[] args) {
        Bottle b1 = new Bottle(3, 0); // ถัง 3 ลิตร
        Bottle b2 = new Bottle(5, 0); // ถัง 5 ลิตร

        System.out.println("------------ Start -----------");

        b2.filled();
        System.out.println("---- Step 1: Fill 5L ----");
        b1.showInfo(); b2.showInfo();

        b2.pourUntilFull(b1);
        System.out.println("---- Step 2: Pour 5L to 3L until full ----");
        b1.showInfo(); b2.showInfo();

        b1.pourAll();
        System.out.println("---- Step 3: Empty 3L ----");
        b1.showInfo(); b2.showInfo();

        b2.pourAll(b1);
        System.out.println("---- Step 4: Move 2L to 3L ----");
        b1.showInfo(); b2.showInfo();

        b2.filled();
        System.out.println("---- Step 5: Fill 5L again ----");
        b1.showInfo(); b2.showInfo();

        b2.pourUntilFull(b1);
        System.out.println("---- Step 6: Pour from 5L to 3L (Result 4L) ----");
        b1.showInfo(); b2.showInfo();

        System.out.println("Now bottle b2 has 4 litres!");
    }
}
public class Rectangle_1 {
    private int width;
    private int length;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public int getArea() {
        return length * width;
    }

    public int getPerimeter() {
        return (length * 2) + (width * 2);
    }
}
    class Test_4 {
    public static void main(String[] args) {
        Rectangle_1 r1 = new Rectangle_1();

        // กำหนดค่าผ่าน Setter
        r1.setLength(4);
        r1.setWidth(6);

        System.out.println("Rectangle: length = " + r1.getLength() + " width = " + r1.getWidth());
        System.out.println("area = " + r1.getArea());
        System.out.println("perimeter = " + r1.getPerimeter());
    }
}
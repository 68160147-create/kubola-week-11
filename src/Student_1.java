public class Student_1 {
    private int id;
    private String name;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
    class Test_3 {
    public static void main(String args[]) {
        Student_1 s1 = new Student_1();

        s1.setId(11);
        s1.setName("jane");

        System.out.println(s1.getId());
        System.out.println(s1.getName());
    }
}
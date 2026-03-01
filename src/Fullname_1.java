public class Fullname_1 {
    private String firstname;
    private String lastname;

    // Constructor
    public Fullname_1(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    // Getter & Setter
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
}

class Employee_1 {
    private int id;
    private Fullname_1 name;
    private double salary;

    public Employee_1(int id, Fullname_1 name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public Fullname_1 getName() { return name; }
    public double getSalary() { return salary; }
}

class Customer_1 {
    private int id;
    private Fullname_1 name;
    private String tel;

    public Customer_1(int id, Fullname_1 name, String tel) {
        this.id = id;
        this.name = name;
        this.tel = tel;
    }

    public int getId() { return id; }
    public Fullname_1 getName() { return name; }
    public String getTel() { return tel; }
}
    class Test_1 {
    public static void main(String[] args) {
        // สร้าง Object โดยใช้ Constructor ทำให้ Code สั้นและสะอาดขึ้น
        Fullname_1 f1 = new Fullname_1("Jane", "Smith");
        Fullname_1 f2 = new Fullname_1("Robert", "Peterson");

        Employee_1 e1 = new Employee_1(111, f2, 20000);
        Customer_1 c1 = new Customer_1(101, f1, "0879208767");

        // การเรียกใช้งานผ่าน Getter Methods
        System.out.println(c1.getId() + " " +
                c1.getName().getFirstname() + " " +
                c1.getName().getLastname() + " " +
                c1.getTel());

        System.out.println(e1.getId() + " " +
                e1.getName().getFirstname() + " " +
                e1.getName().getLastname() + " " +
                e1.getSalary());
    }
}
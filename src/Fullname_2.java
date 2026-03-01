class Fullname_2 {
    private String firstname;
    private String lastname;

    // Constructor ช่วยให้สร้าง Object และกำหนดค่าได้ในบรรทัดเดียว
    public Fullname_2(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    // Getter & Setter
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public void display() {
        System.out.print(firstname + " " + lastname);
    }
}

    class Customer_2 {
    private int id;
    private Fullname_2 name;
    private String tel;

    public Customer_2(int id, Fullname_2 name, String tel) {
        this.id = id;
        this.name = name;
        this.tel = tel;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Fullname_2 getName() { return name; }
    public void setName(Fullname_2 name) { this.name = name; }

    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }

    public void display() {
        System.out.print(id + " ");
        if (name != null) name.display();
        System.out.println(" " + tel);
    }
}

    class Employee_2 {
    private int id;
    private Fullname_2 name;
    private double salary;

    public Employee_2(int id, Fullname_2 name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Fullname_2 getName() { return name; }
    public void setName(Fullname_2 name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void display() {
        System.out.print(id + " ");
        if (name != null) name.display();
        System.out.println(" " + salary);
    }
}
    class Test {
    public static void main(String[] args) {
        // สร้าง Object ของชื่อก่อน
        Fullname_2 f1 = new Fullname_2("Jane", "Smith");
        Fullname_2 f2 = new Fullname_2("Robert", "Peterson");

        // สร้าง Customer และ Employee พร้อมกำหนดค่าทันที
        Customer_2 c1 = new Customer_2(101, f1, "0879208767");
        Employee_2 e1 = new Employee_2(111, f2, 20000);

        // แสดงผล
        c1.display();
        e1.display();

        // หากต้องการเปลี่ยนเบอร์โทรศัพท์ภายหลัง (ใช้ Setter)
        c1.setTel("099-999-9999");
    }
}
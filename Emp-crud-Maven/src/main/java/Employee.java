
public class Employee {

    private int id;
    private String name;
    private String email;
    private double salary;

    // Empty constructor
    public Employee() {}

    // Constructor for fetching from DB (id, name, email, salary)
    public Employee(int id, String name, String email, double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.salary = salary;
    }

    // Constructor for inserting (name, email, salary)
    public Employee(String name, String email, double salary) {
        this.name = name;
        this.email = email;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public double getSalary() {
        return salary;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
}

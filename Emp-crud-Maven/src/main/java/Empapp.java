// EmpApp.java

public class Empapp {                     // <-- class name matches file EmpApp.java

    static void menu() {
        System.out.println(
            "List of Operations\n-----------------------\n" +
            "1. Insert\n" +
            "2. Update (salary)\n" +
            "3. Find by id\n" +
            "4. Find all\n" +
            "5. Delete\n" +
            "6. Exit\n" +
            "Enter your choice:"
        );
    }

    public static void main(String[] args) {
        Employeedao edao = new Employeedao();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                menu();
                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid integer choice.");
                    sc.nextLine(); // consume invalid input
                    continue;
                }
                int ch = sc.nextInt();
                sc.nextLine(); // consume newline after int

                switch (ch) {
                    case 1:
                        System.out.println("Enter employee name:");
                        String name = sc.nextLine().trim();
                        System.out.println("Enter employee email:");
                        String email = sc.nextLine().trim();
                        System.out.println("Enter salary:");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Invalid salary. Operation cancelled.");
                            sc.nextLine();
                            break;
                        }
                        double salary = sc.nextDouble();
                        sc.nextLine(); // consume newline
                        Employee e1 = new Employee(0, name, email, salary);
                        int res1 = edao.save(e1);
                        if (res1 == 1) System.out.println("Record Inserted Successfully: " + e1);
                        else System.out.println("Record not inserted");
                        break;
import java.util.*;

class EmployeeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ----------- Part A: Fetch Data from Employee Table (Simulated) ------------
        System.out.println("=== Part A: Employee Data ===");
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", 50000),
                new Employee(2, "Alice", 60000),
                new Employee(3, "Bob", 55000)
        );
        for (Employee e : employees) {
            System.out.println("EmpID: " + e.EmpID + ", Name: " + e.Name + ", Salary: " + e.Salary);
        }

        // ----------- Part B: CRUD on Product Table ------------
        ProductCRUD productApp = new ProductCRUD();
        int choice;
        do {
            System.out.println("\n=== Product Menu ===");
            System.out.println("1. Insert Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Go to Student App (MVC)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Price, Quantity: ");
                    productApp.create(new Product(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextInt()));
                    break;
                case 2:
                    productApp.read();
                    break;
                case 3:
                    System.out.print("Enter ProductID and new Price: ");
                    productApp.update(sc.nextInt(), sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter ProductID to delete: ");
                    productApp.delete(sc.nextInt());
                    break;
                case 5:
                    StudentView studentView = new StudentView();
                    studentView.menu();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}

// -------------------- Employee (Part A) --------------------
class Employee {
    int EmpID;
    String Name;
    double Salary;
    Employee(int id, String name, double salary) {
        EmpID = id;
        Name = name;
        Salary = salary;
    }
}

// -------------------- Product CRUD (Part B) --------------------
class Product {
    int id;
    String name;
    double price;
    int qty;
    Product(int id, String name, double price, int qty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
}

class ProductCRUD {
    List<Product> products = new ArrayList<>();

    void create(Product p) {
        products.add(p);
        System.out.println("✅ Product added successfully!");
    }

    void read() {
        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }
        System.out.println("=== Product List ===");
        for (Product p : products) {
            System.out.println("ID: " + p.id + ", Name: " + p.name +
                    ", Price: " + p.price + ", Qty: " + p.qty);
        }
    }

    void update(int id, double newPrice) {
        for (Product p : products) {
            if (p.id == id) {
                p.price = newPrice;
                System.out.println("✅ Product updated!");
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }

    void delete(int id) {
        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                System.out.println("✅ Product deleted!");
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }
}

// -------------------- Student Management (MVC - Part C) --------------------
class Student {
    int id;
    String name;
    String dept;
    int marks;
    Student(int id, String name, String dept, int marks) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }
}

class StudentController {
    List<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added successfully!");
    }

    void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }
        for (Student s : students) {
            System.out.println("ID: " + s.id + ", Name: " + s.name +
                    ", Dept: " + s.dept + ", Marks: " + s.marks);
        }
    }

    void updateStudent(int id, int marks) {
        for (Student s : students) {
            if (s.id == id) {
                s.marks = marks;
                System.out.println("✅ Student marks updated!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    void deleteStudent(int id) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                System.out.println("✅ Student deleted!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }
}

class StudentView {
    void menu() {
        Scanner sc = new Scanner(System.in);
        StudentController controller = new StudentController();
        int choice;
        do {
            System.out.println("\n=== Student Menu ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit Student App");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID, Name, Dept, Marks: ");
                    controller.addStudent(new Student(sc.nextInt(), sc.next(), sc.next(), sc.nextInt()));
                    break;
                case 2:
                    controller.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter ID and new Marks: ");
                    controller.updateStudent(sc.nextInt(), sc.nextInt());
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    controller.deleteStudent(sc.nextInt());
                    break;
                case 5:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }
}

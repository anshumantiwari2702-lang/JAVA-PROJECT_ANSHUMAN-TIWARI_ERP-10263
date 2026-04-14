// ============================================================
//  School Administration Management System
//  OOP Concepts: Inheritance, Polymorphism, Method Overriding
//  Language: Java
// ============================================================
 
// ─────────────────────────────────────────────
// BASE CLASS: Person
// ─────────────────────────────────────────────
class Person {
    // Private attributes (Encapsulation)
    private String name;
    private int age;
 
    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
 
    // Method to be overridden by subclasses (Polymorphism)
    public void showRole() {
        System.out.println("I am a Person in the school system.");
    }
 
    // Getters
    public String getName() { return name; }
    public int getAge()     { return age; }
 
    // Display basic info
    public void displayInfo() {
        System.out.println("  Name : " + name);
        System.out.println("  Age  : " + age);
    }
}
 
 
// ─────────────────────────────────────────────
// SUBCLASS: Teacher  (extends Person)
// ─────────────────────────────────────────────
class Teacher extends Person {
    // Teacher-specific attributes
    private String subject;
    private double salary;
 
    // Constructor — calls super() to initialize inherited fields
    public Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary  = salary;
    }
 
    // Method Overriding
    @Override
    public void showRole() {
        System.out.println("I am a Teacher. I teach students.");
    }
 
    // Getters
    public String getSubject() { return subject; }
    public double getSalary()  { return salary; }
 
    // Display full teacher info
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Subject : " + subject);
        System.out.println("  Salary  : Rs. " + salary);
    }
}
 
 
// ─────────────────────────────────────────────
// SUBCLASS: Student  (extends Person)
// ─────────────────────────────────────────────
class Student extends Person {
    // Student-specific attributes
    private int rollNumber;
    private String course;
 
    // Constructor — calls super() to initialize inherited fields
    public Student(String name, int age, int rollNumber, String course) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.course     = course;
    }
 
    // Method Overriding
    @Override
    public void showRole() {
        System.out.println("I am a Student. I study subjects.");
    }
 
    // Getters
    public int getRollNumber() { return rollNumber; }
    public String getCourse()  { return course; }
 
    // Display full student info
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Roll No : " + rollNumber);
        System.out.println("  Course  : " + course);
    }
}
 
 
// ─────────────────────────────────────────────
// MAIN CLASS
// ─────────────────────────────────────────────
public class SchoolAdminSystem {
 
    public static void main(String[] args) {
 
        System.out.println("========================================");
        System.out.println("  School Administration Management System");
        System.out.println("========================================\n");
 
        // ── Create objects ──────────────────────────────────────
        Teacher t1 = new Teacher("Mr. Ali Khan",    38, "Mathematics", 55000);
        Teacher t2 = new Teacher("Ms. Priya Sharma", 30, "Physics",    48000);
        Student s1 = new Student("Sara Ahmed",  20, 101, "B.Sc Computer Science");
        Student s2 = new Student("Ravi Verma",  19, 102, "B.Sc Electronics");
 
        // ── Polymorphism: Person[] array holds subclass objects ──
        Person[] people = new Person[4];
        people[0] = t1;
        people[1] = t2;
        people[2] = s1;
        people[3] = s2;
 
        // ── Dynamic Method Dispatch ──────────────────────────────
        System.out.println("--- Role Display (Runtime Polymorphism) ---");
        for (Person p : people) {
            p.showRole();   // Correct overridden method is called at runtime
        }
 
        // ── Detailed Info Display ────────────────────────────────
        System.out.println("\n--- Teacher Records ---");
        for (Person p : people) {
            if (p instanceof Teacher) {
                System.out.println("\nTeacher Details:");
                p.displayInfo();
            }
        }
 
        System.out.println("\n--- Student Records ---");
        for (Person p : people) {
            if (p instanceof Student) {
                System.out.println("\nStudent Details:");
                p.displayInfo();
            }
        }
 
        System.out.println("\n========================================");
        System.out.println("  Program Completed Successfully.");
        System.out.println("========================================");
    }
}
  

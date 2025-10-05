import java.util.Scanner;

abstract class Person
{
    private String name;
    private int age;
    private String email;

    Person(String name, int age, String email)
    {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    // Encapsulation:
    public String get_name()
    {
        return name;
    }

    public int get_age()
    {
        return age;
    }

    public String get_email()
    {
        return email;
    }
    public abstract void displayDetails();
}

class Student extends Person
{
    private String course_applied;

    Student(String name, int age, String email, String courseApplied)
    {
        super(name, age, email);
        this.course_applied = courseApplied;
    }

    public String get_course_applied()
    {
        return course_applied;
    }

    void Selected_course(String course_applied)
    {
        this.course_applied = course_applied;
    }

    // Polymorphism: overriding abstract method
    @Override
    public void displayDetails()
    {
        System.out.println("---- Student Details ----");
        System.out.println("Name: " + get_name());
        System.out.println("Age: " + get_age());
        System.out.println("Email: " + get_email());
        System.out.println("Course Applied: " + get_course_applied());
    }
}

class Teacher extends Person {
    private String subject;

    Teacher(String name, int age, String email, String subject) {
        super(name, age, email);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("---- Teacher Details ----");
        System.out.println("Name: " + get_name());
        System.out.println("Age: " + get_age());
        System.out.println("Email: " + get_email());
        System.out.println("Subject: " + getSubject());
    }
}

interface Admission_Fees
{
   public void Check();
}

class Fees implements Admission_Fees {
    private int fees;
    private boolean checking;

    Fees(int fees) {
        this.fees = fees;
        this.checking= fees >= 1000;
    }

    public boolean check_fees_is_paid() {
        return checking;
    }
    @Override
    public void Check()
    {
        if (checking)
        {
            System.out.println("Amount Paid.");
            System.out.println("\n🎉 Successful! Welcome!");
        }
        else
        {
            System.out.println("Please Complete the Course Fees");
        }
    }
}

public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();
        sc.nextLine();


        System.out.print("Enter Your Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course Applied: ");
        String course = sc.nextLine();

        System.out.println("Course Fees: 1000");

        System.out.print("Please Pay Course Fees: ");
        int fees = sc.nextInt();

        Student obj1 = new Student(name, age, email, course);
        Teacher obj2 = new Teacher("Chetan Dhakad Sir",25,"Chetan@gmail.com","Java Programming Language");
        Fees obj3 = new Fees(fees);

        System.out.println("\n=== Admission Details ===");
        obj1.displayDetails();
        obj2.displayDetails();
        obj3.Check();
    }
}

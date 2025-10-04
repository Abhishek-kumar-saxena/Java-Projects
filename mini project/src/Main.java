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
    public void displayDetails() {
        System.out.println("---- Student Details ----");
        System.out.println("Name: " + get_name());
        System.out.println("Age: " + get_age());
        System.out.println("Email: " + get_email());
        System.out.println("Course Applied: " + get_course_applied());
    }
}

class Admission_Fees
{
    private int Fees;

    Admission_Fees(int Fees)
    {
        this.Fees=Fees;
    }
    void Check()
    {
        if(Fees>=10000)
        {
            System.out.println("Total Amount Paid.");
            System.out.println("\n🎉 Admission Successful! Welcome!");
        }
        else
        {
            System.out.println("Please Complete the Admission Fees");
        }
    }
}

public class Main {
    public static void main(String[] args)
    {
        Student obj1 = new Student("Abhishek Kumar Saxena",20,"joy@gmail.com","BTECH(Computer Science)");

        System.out.println("=== Admission Details ===");
        obj1.displayDetails();

        Admission_Fees obj2 = new Admission_Fees(10000);
        obj2.Check();
    }
}


// Grandparent class
class BankingSector
{
    void banking()
    {
        System.out.println("Bank provides credit and deposit services.");
    }

    public static void main(String[] args)
    {
        Main.main(args);
    }
}

// Parent class
class Employee extends BankingSector
{
    void salary()
    {
        System.out.println("Employee receives salary.");
    }
}

// Child class
class Manager extends Employee
{
    void work()
    {
        System.out.println("Manager manages banking activities.");
    }
}

// Main class
public class Main
{
    public static void main(String[] args)
    {
        Manager m = new Manager();

        m.banking();
        m.salary();
        m.work();
    }
}

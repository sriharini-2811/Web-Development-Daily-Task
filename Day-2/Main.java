// Parent class
class Car
{
    void mileage()
    {
        System.out.println("Car has mileage.");
    }

    public static void main(String[] args)
    {
        Main.main(args);
    }
}

// First child class
class BMW extends Car
{
    void capacity()
    {
        System.out.println("BMW mileage is 18 km/l.");
    }
}

// Second child class
class Audi extends Car
{
    void capacity()
    {
        System.out.println("Audi mileage is 15 km/l.");
    }
}

// Main class
public class Main
{
    public static void main(String[] args)
    {
        BMW b = new BMW();
        b.mileage();
        b.capacity();

        Audi a = new Audi();
        a.mileage();
        a.capacity();
    }
}

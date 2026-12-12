class Shop
{
    void sell()
    {
        System.out.println("Shop sells products");
    }

    public static void main(String[] args)
    {
        Customer c = new Customer();

        c.sell();
        c.buy();
    }
}

class Customer extends Shop
{
    void buy()
    {
        System.out.println("Customer buys products");
    }
}

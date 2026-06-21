public class Asset
{
    protected String name;
    protected double price;
    protected int quantity;

    public Asset(String name, double price, int quantity)
    {
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }
    public double getValue()
    {
        return price*quantity;
    }
}


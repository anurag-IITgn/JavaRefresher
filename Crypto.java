public class Crypto extends Asset implements Tradable
{


    public Crypto(String name, double price, int quantity)
    {
        super(name,price,quantity);
    }
    @Override
    public void buy(int qty)
    {
        quantity+=qty;
    }
    public void sell(int qty)
    {
        if(quantity>=qty)
        {
            quantity-=qty;
        }
    }
    @Override
    public String toString()
    {
        return "Crypto: " + name +
            " Qty: " + quantity;
    }
}

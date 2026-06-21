public class Stock extends Asset implements Tradable
{
    public Stock(String name,double price, int quantity)
    {
        super(name, price, quantity);
    }
    @Override
    public void buy(int qty)
    {
        quantity+=qty;
    }
    @Override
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
        return "Stock:"+ name+" "+ "Quantity:"+ " "+quantity;
    }

}

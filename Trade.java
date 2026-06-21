import java.util.ArrayList;
public class Trade
{
    private String stockname;
    private double BuyPrice;
    private int quantity;
    private static int tradeCount=0;

    public Trade( String stockname, double BuyPrice, int quantity)
    {
        this.stockname= stockname;
        this.BuyPrice= BuyPrice;
        this.quantity= quantity;
        tradeCount++;

    }

    public int buyMoreShares(int qty)
    {
        quantity=quantity+ qty;
        return quantity;
    }

    public int sellShares(int qty)
    {
        if (quantity>=qty)
        {quantity = quantity-qty;};
        return quantity;
    }

    public String toString()
    {
       return stockname+" "+BuyPrice+" "+quantity;
    }
    public static int getTradeCount()
    {
        return tradeCount;
    }


    public String getStockname()
    {
        return stockname;
    }
    public double getInvestmentValue()
    {
        return BuyPrice*quantity;
    }

    public static void main(String[] args)
    {
        Trade t1= new Trade("Reliance", 1500,10);
        Trade t2= new Trade("TCS", 3500, 5);

        t1.buyMoreShares(5);
        t1.sellShares(3);


        ArrayList<Trade> trades = new ArrayList<>();
        trades.add(t1);
        trades.add(t2);


        for(int i = 0; i< trades.size(); i++)
        {
            System.out.println(trades.get(i).getStockname()+" "+
            //trades.get(i).getBuyPrice()+" "+
            trades.get(i).getInvestmentValue()  );

        }
        System.out.println(Trade.getTradeCount());
    }
}
import java.util.ArrayList;
public class Portfolio
{
    private ArrayList<Asset> assets;

    public Portfolio()
    {
        assets = new ArrayList<>();
    }

    public void addAsset(Asset asset)
    {
        assets.add(asset);
    }

    public void printPortfolio()
    {
        for (Asset asset : assets) {
            System.out.println(asset);
        }
    }
    public double getTotalValue()
    {
        double total = 0;
        for(Asset asset : assets)
        {
            total+=asset.getValue();
        }
        return total;
    }
}














   /* private ArrayList<Trade> trades;
    public Portfolio()
    {
        trades= new ArrayList<>();
    }
    public void addTrade(Trade trade)
    {
        trades.add(trade);
    }
    public void printPortfolio()
    {
        for(Trade trade : trades)
        {
            System.out.println(trades);
        }
    }
    public double getTotalInvestment()
    {
        double total=0;
        for(Trade trade : trades)
        {
            total+=trade.getInvestmentValue();
        }
        return total;
    }*/


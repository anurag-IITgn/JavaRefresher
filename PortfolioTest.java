import java.util.ArrayList;

public class PortfolioTest {
    public static void main(String[] args) {
        Stock s1 = new Stock("Reliance", 1500, 10);
        Crypto c1 = new Crypto("Bitcoin", 50000, 2);
        Portfolio p = new Portfolio();
        p.addAsset(s1);
        p.addAsset(c1);

        p.printPortfolio();
        System.out.println(p.getTotalValue());
    }
}







        /*Trade t1 = new Trade("Reliance", 1500, 10);
        Trade t2 = new Trade ("TCS", 3500, 5);
        Portfolio P = new Portfolio();
        P.addTrade(t1);
        P.addTrade(t2);

        P.printPortfolio();
       // ArrayList<Asset> assets;
    }*/



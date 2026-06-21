import java.util.ArrayList;

public class tradeclass {
    public static void main(String[] args) {
        ArrayList<String> portfolio= new ArrayList<>();
        portfolio.add("Reliance");
        portfolio.add("TCS");
        portfolio.add("Infy");
        portfolio.add("HDFC");
                for(int i=0;i<portfolio.size();i++){
                    System.out.println(portfolio.get(i));

                    {
                    int[] prices = {120, 450, 300, 900, 150};
                    int larg=0;
                        {
                    for(int k=0;k<prices.length-1;k++)
                    {
                        if (prices[k]>prices[k+1])
                        {larg=prices[k];}
                    }

                    }
                        System.out.println("The largest in the array is"+ " "+ larg);}

                }
    }
}

import java.util.ArrayList;
import java.util.Scanner;
public class entry
{
    public static void main(String[] args)
    {
        ArrayList<Integer> testlist = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of entries in the arraylist you want" + " " );
        int n= sc.nextInt();
        for(int i =0;i<n;i++)
        {
            System.out.println("now enter number"+ (i+1));
            int k=sc.nextInt();
            testlist.add(k);
        }
        for(Integer num : testlist)
        {System.out.println(num);}
    }
}

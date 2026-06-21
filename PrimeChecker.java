import java.util.Scanner;
    public class PrimeChecker
    {
        static void prime(int n)
        {
            if(n <= 1)
            {
                System.out.println(n + " is not prime");
                return;
            }
            int c = 0;
            for(int i = 2; i < n; i++)
            {
                if(n % i == 0)
                {
                    c++;
                }
            }
            if(c == 0)
                System.out.println(n + " is prime");
            else
                System.out.println(n + " is not prime");
        }
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
                    int n = sc.nextInt();
            prime(n);
           // prime(18);
          //  prime(1);
        }
    }


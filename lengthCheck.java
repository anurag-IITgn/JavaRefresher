import java.util.Scanner;
public class lengthCheck {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
        int[] num= new int[n];
        sc.nextLine();
     String st = sc.nextLine();
     lengthCheck(num, st);
    }
    static void lengthCheck(int[] n,String s)
    {
        System.out.println("The length of string is" + " "+ s.length());
        System.out.println("The length of the array is" + " "+ n.length);
    }
}

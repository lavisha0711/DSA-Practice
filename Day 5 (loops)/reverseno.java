//print the reverse of a number
import java.util.Scanner;

public class reverseno
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to be reversed");
        int n = sc.nextInt();

        while( n > 0)
        {
            //last digit of a number = num%10
            
            int lastdigit = n % 10;
            System.out.print(lastdigit);

            //to remove last digit of a number = num / 10
            n = n/10;

        }
    }
}
// check if a number is prime or not
import java.util.Scanner;

public class isprime
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number you want to check:");
        int num = sc.nextInt();

        if(num == 2)
        {
            System.out.println("the number entered is prime");
        }
        else
        {
        boolean isprime = true;
        for(int i = 2; i<=num-1; i++)// foe better optimization replace i <= num-1 with i<= math.sqrt(n)
        {
            if(num % i== 0) // that means the number is divisible by i which is not 1 or itself the number
            {
                isprime = false;
            }
        }
        if(isprime == true)
        {
            System.out.println("the number entered is prime");
        }
        else
        {
            System.out.println("The number  enetered is not prime");
        }
    }
        sc.close();

    }
}
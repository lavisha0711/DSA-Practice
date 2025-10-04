//Write a program that reads a set of integers, and then prints the sum of the even and odd integers.
import java.util.*;

public class ques1
{
    public static void main(String[] main)
    {
        Scanner sc = new Scanner(System.in);

        int number;
        int choice;
        int evenSum = 0;
        int oddSum = 0;

        do
        {
            System.out.print("Enter a number:");
            number = sc.nextInt();

            if(number%2 == 0)
            { 
                System.out.println("number is even");
                evenSum += number;
            }
            else
            {
                System.out.println("number is odd");
                oddSum += number;
            }

        
        System.out.println("If you want to continue print 1 for yes otherwise 0 for no");
        choice = sc.nextInt();

        }while(choice == 1);

        System.out.println("The sum of even numbers is " +evenSum);
        System.out.println("The sum of odd numbers is " +oddSum );
    }
}
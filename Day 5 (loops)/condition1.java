import java.util.*;

public class condition1
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = scn.nextInt();

        if(num >= 0)
        {
            System.out.println("number is positive");
        }
        else
        {
            System.out.println("number is negative");
        }
    }
}
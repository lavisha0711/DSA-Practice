// WAP to print a multiplication table of a number n as entere by the user
import java.util.*;
public class ques4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int num = sc.nextInt();

        for(int i =1; i<=10; i++)
        {
            System.out.println(num+" * "+ i + " = " +num*i);
        }
    }
}
// print the sum of n natural numbers

import java.util.*;

public class naturalno
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n = sc.nextInt();

        int sum = 0;
        int i =1;
        while(i<= n)
        {
            sum += i;
            i++;
        }
        System.out.println("the sum is:" +sum);

    }
}
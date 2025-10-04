import java.util.*;

public class logicalor
{
    public static void main(String[] args)
    {
    Scanner scn = new Scanner(System.in);
    System.out.println("Enter the number");
    int num = scn.nextInt();

    if(num % 3 == 0 || num  % 5 == 0)
    {
        System.out.println("the number is : " + num);
    }

}}
import java.util.*;

public class print{
public static void main(String[] args)
{
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of elements:");
    int num =sc.nextInt();

    if(num %2 == 0 && num % 3 == 0)
    {
        System.out.println("the number is : " +num);
    }
}
}
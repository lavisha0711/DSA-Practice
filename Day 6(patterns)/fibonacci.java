import java.util.*;
public class fibonacci
{
    public static void main(String[] args)
    {
        int prev = 1;
        int last = 0;
        int curr;
        
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the range to which you have to print");
        int range = sc.nextInt();

        for(int i =1; i<=range; i++)
        {
            System.out.println(last);
            curr = prev + last;
            last = prev;
            prev = curr;
        }


    }
}
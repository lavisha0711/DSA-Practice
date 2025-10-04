import java.util.*;
public class invertpyramid
{
    public static void inverted_pyramid(int n)
    {
        //for lines
        for(int i = 1;i<=n; i++)
        {
            //for spaces
            for(int j =1; j<= n-i; j++)
            {
                System.out.print(" ");
            }
            //for stars
            for(int j =1; j<=i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENter the number of rows:");
        int n = sc.nextInt();

        inverted_pyramid(n);
    }

}
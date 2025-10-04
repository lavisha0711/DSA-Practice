import java.util.*;
public class factfunc
{
    public static int factfunc(int n )
    {
        int fact =1;

        for( int i=1; i<=n; i++)
        {
            fact = fact*i;
        }
        return fact;
    }
    public static int bincoff(int n, int r)
    {
        int n_fact = factfunc(n);
        int r_fact = factfunc(r);
        int nr_fact = factfunc(n-r);

        int result = n_fact / (r_fact * nr_fact);

        return result;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n:");
        int n = sc.nextInt();
        System.out.print("Enter the value of r:");
        int r = sc.nextInt();
        


        int res = factfunc(n);
        System.out.println(res);

        System.out.print(bincoff(n,r));
    }
}
import java.util.Scanner;
public class fibonacciarray
{
    public static void fibonacci_array(int[] arr,int n)
    {
        for(int i=2;  i<arr.length; i++)
        {
            arr[i] = arr[i-1] +arr[i-2];
            System.out.print(arr[i] +" ");
        }
        System.out.println();
        System.out.println("The xth element of fibonacci series is :" +arr[n-1]);

    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        arr[0] =0;
        arr[1] =1;
        System.out.print(arr[0] +" "+arr[1] +" ");
        fibonacci_array(arr,n);
    }
}
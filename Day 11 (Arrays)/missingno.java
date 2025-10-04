import java.util.Scanner;

public class missingno
{
    public static int missing_No(int arr[] ,int n)
    {
        int sum = 0;
        for(int i =0; i<arr.length; i++)
        {
            sum += arr[i];
        }
        int ans = n *(n+1) /2;

        return ans - sum;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENter the size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i =0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The missing element is :" +missing_No(arr,n));
    }
}
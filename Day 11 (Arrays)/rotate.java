// rotate an array by 1 left rotation
import java.util.Scanner;
public class rotate
{
    public static void rotate_array(int[] arr)
    {
        int n = arr.length;
        int temp = arr[n-1];

        for(int i = n-2;i>=0; i--)
        {
            arr[i+1] = arr[i];
        }
        arr[0] =temp;
        System.out.println("Array after one rotation:");
        for(int i =0;i<arr.length; i++ )
        {
            System.out.print(arr[i] +" ");
        }
        
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENter the size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter elements of array:");
        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        rotate_array(arr);
    }
}
import java.util.Scanner;
public class occurence
{
    public static void check_occurence(int[] arr, int x)
    {
        int count = 0;
        for(int i =0; i<arr.length; i++)
        {
            if(arr[i] == x)
            {
                count++;
            }
        }
        System.out.println("The occurence of X in array is:" +count +"times");
    }
    public static int last_Occurence(int[] arr,int x)
    {
        int last_index = -1;
        for(int i =0; i<arr.length; i++)
        {
            if(arr[i] == x)
            {
                last_index = i;
            }
        }
        return last_index;
    }
    public static int strict_greater(int[] arr,int x)
    {
        int count =0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] > x)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements of array:");
        for(int i =0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the value of x:");
        int x = sc.nextInt();
        check_occurence(arr,x);

        System.out.println(last_Occurence(arr,x));

        System.out.println("the number of elements strictly greatrer than x are:" +strict_greater(arr,x));

    }
}
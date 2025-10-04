//find the unique element in the array where all elemts are repeated twice with one value 
//being unique only  positive  present in the araray
import java.util.Scanner;
public class uniqueelement
{
    public static int uniqueelement(int[] arr)
    {
        for(int i=0; i<arr.length;i++)
        {
            for(int j= i+1; j<arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    arr[i] = arr[j] = -1;
                }
            }
        }
        int ans = -1;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i] > 0)
            {
                ans = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array:");
        int n = sc.nextInt();

        System.out.println("Enter the elements of array:");
        int[] arr = new int[n];
        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println(uniqueelement(arr));
    }
}
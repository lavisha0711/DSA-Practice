//return the first value that is repeating in the array if no value is repeating  return -1
import java.util.Scanner;
public class firstrepeatvalue
{
    public static int first_repeat_value(int[] arr)
    {
        
        for(int i=0;i<arr.length; i++)
        {
            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[i] == arr[j])
                {
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n = sc.nextInt();

        System.out.println("Enter the elememts of the array:");
        int[] arr= new int[n];
        for(int i=0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println(first_repeat_value(arr));
    }
}
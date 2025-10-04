//Find the total number of pairs whose sum is equal to the target value . 
import java.util.Scanner;
public class sumofpairs
{
    public static void Sum_ofpairs(int[] arr, int target)
    {
        int ans=0;
        for(int i=0; i<arr.length; i++)
        {
            int curr = arr[i];

            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[i]+arr[j] == target)
                {
                    System.out.println("The pairs are: " +curr+ "," +arr[j]);
                    ans++;
                }
            }
        }
        System.out.println(ans);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n = sc.nextInt();

        System.out.println("Enter the elements of the array:");
        int[] arr = new int[n];

        for(int i =0; i<arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target value:");
        int target = sc.nextInt();
        

        Sum_ofpairs(arr,target);
    }

}



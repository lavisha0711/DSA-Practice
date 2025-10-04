import java.util.Scanner;
public class binarysearch
{
    public static int binarysearch(int arr[] , int key)
    {
        int start =0 , end = arr.length -1;
        
        while (start <= end)
        {
            int mid = (start +end) /2;
            if(arr[mid]==key)
            {
                return mid;
            }
            else if(arr[mid] > key)
            {
                end = mid -1;
            }
            else
            {
                start = mid +1;
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        int[] arr = {1,3,4,5,6,7,8,90};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the key:");
        int key = sc.nextInt();
        System.out.print("the key is found at index:" +binarysearch(arr,key));

    }
}
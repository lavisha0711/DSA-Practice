//write a program to find the second largest elemnt of array without sorting
public class secondlargest
{
    public static int secondlargest(int[] arr)
    {
        int largest = Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;

        for(int i =0;i<arr.length; i++)
        {
            if(arr[i] > largest)
            {
                secondlargest= largest;
                largest = arr[i];
            }
            else if(arr[i] > secondlargest && arr[i] != largest)
            {
                secondlargest = arr[i];
            }
        }
        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }
    public static void main(String[] args)
    {
        int arr[] = {1,2,4,5,66,77,88,99,223,5};
        System.out.println(secondlargest(arr));
    }
}
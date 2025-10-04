public class largestelement
{
    public static int largestelement(int[] arr)
    {
        int largest = Integer.MIN_VALUE;  // IN JAVA THIS DENOTES -INFINITY
        for(int i = 0; i<arr.length; i++)
        {
            if(arr[i]>largest)
            {
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args)
    {
        int arr[] = {1,3,5,6,7,8,90};
        System.out.println("The largest element is:" +largestelement(arr));
    }
}
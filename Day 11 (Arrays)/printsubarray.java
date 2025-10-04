public class printsubarray
{
    public static void print_subarray(int[] arr)
    {
        for(int start =0; start<arr.length;start++)
        {
            for(int end = start; end<arr.length; end++)
            {
                for(int k =start; k<=end;k++)
                {
                    System.out.print(arr[k]);
                }
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        int arr[] ={1,2,3,4,5,6};
        print_subarray(arr);
    }
}
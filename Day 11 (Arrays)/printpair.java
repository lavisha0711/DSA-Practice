public class printpair
{
    public static void printpair(int arr[])
    {
        for(int i =0; i<arr.length; i++)
        {
            int curr= arr[i];
            for(int j = i; j<arr.length; j++)
            {
                System.out.print("(" +curr+ "," +arr[j]+ ")");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        int arr[] = {1,3,5,6,7,8,90};
        printpair(arr);
    }
}
  
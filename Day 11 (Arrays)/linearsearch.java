//Find that element is present in array or not if yes then printtrue and if not then false

public class linearsearch
{
    public static boolean linearsearch(int arr[] , int key)
    {
        for(int i =0; i< arr.length; i++)
        {
            if(arr[i] == key)
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args)
    {
        int arr[] = {2,5,6,7,8,9,10};
        int key = 10;
        System.out.println(linearsearch(arr,key));
    }
}
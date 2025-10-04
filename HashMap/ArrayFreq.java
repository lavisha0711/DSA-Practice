// find the most frequent element in an arrya if there are multiple elements that occur maximum number of times then print 
// any one of them.
import java.util.*;
public class ArrayFreq
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int el : arr)
        {
            if(!mp.containsKey(el))
            {
                mp.put(el,1);
            }
            else
            {
                mp.put(el,mp.get(el)+1);
            }
        }
        System.out.println(mp.entrySet());
        int maxFreq =0;
        int ansKey =-1;
        for(var e : mp.entrySet())
        {
            if(e.getValue() > maxFreq)
            {
                maxFreq = e.getValue();
                ansKey = e.getKey();
            }
        }
        System.out.println("The element in the arry with maximum freuency is: " + ansKey);
    }
}
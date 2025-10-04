import java.util.Scanner;
public class Countvowels
{
    public static int Countvowels(String str)
    {
        int count = 0;
        for(int i=0; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch == 'a'|| ch == 'o'||ch == 'i'||ch == 'e'||ch == 'u')
            {
                count ++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to count vowels in it:");
        String str = sc.next();
        System.out.println(Countvowels(str));


    }
}
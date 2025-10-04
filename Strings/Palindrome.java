import java.util.*;
public class Palindrome{
    public static boolean checkPalindrome(String str)
    {
        int i=0;
        int j= str.length()-1;
        while(i<=j){
        if(str.charAt(i)!=str.charAt(j)) return false;
        i++;
        j--;
        }
        return true;

    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string you want to check palindrome:");
        String str = sc.next();
        if(checkPalindrome(str))
        {
            System.out.println(str +"is a palindrome string");
        }
        else
        {
            System.out.println(str +"is not a palindrome string");
        }
    }
}
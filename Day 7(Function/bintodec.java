import java.util.*;
public class bintodec
{
    public static void bintodec(int binnum)
    {
        int myNum = binnum;
        int pow = 0;
        int decNum = 0;

        while(binnum > 0)
        {
            int lastdigit = binnum % 10;
            decNum = decNum + (lastdigit * (int)Math.pow(2 , pow));

            pow++;

            binnum = binnum / 10;
        }
        System.out.println("decimal of " + myNum + " is " + decNum);

    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the binary number:");
        int binnum = sc.nextInt();
        bintodec(binnum);
    }
}
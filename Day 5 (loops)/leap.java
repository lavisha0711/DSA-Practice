import java.util.*;

public class leap
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  year to check if it is leap or not:");
        int year = sc.nextInt();

        // A leap year is a year that is exactly divided by 4 except the century years(years ending with 00)
        //a century year is leap year only if it is perfectly divisible by 400

        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) 
        { 
            System.out.println(year + " is a leap year"); 
        } else 
        { 
            System.out.println(year + " is not a leap year"); 
        }

    }
}
import java.util.*;
public class switchday
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter day number (1-7):");
        int day = scn.nextInt();
        switch(day)
        {
        case 1: 
            System.out.println("MONDAY");
            break;
        case 2: 
            System.out.println("TUESDAY");
            break;
        case 3: 
            System.out.println("WEDNESDAY");
            break;
        case 4: 
            System.out.println("THURSDAY");
            break;
        case 5: 
            System.out.println("FRIDAY");
            break;
        case 6: 
            System.out.println("SATURDAY");
            break;
        case 7: 
            System.out.println("SUNDAY");
            break;
        default:
            System.out.println("INVALID DAY");
            break;
        }
    }

}
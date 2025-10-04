import java.util.*;

public class inputoutput
{
    public static void main(String[] args)

    {
        Scanner scn = new Scanner(System.in);

        System.out.println("enter the no:");
        int num = scn.nextInt();
        scn.nextLine();

        System.out.println("you entered:"  +num);

        System.out.println("enter the string:");
        String r = scn.next();
        scn.nextLine();

        System.out.println("you entered:"  +r);

        System.out.println("enter the sentence:");
        String name = scn.nextLine();

        System.out.println("you entered:"  +name);




        scn.close();
    }
}
// printing the star pattern
import java.util.*;

public class starpattern
{
    public static void main(String[] args)
    {
        for(int line =1; line<=4; line++)
        {
            for(int star=1; star<=line; star++)  // for one line
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}


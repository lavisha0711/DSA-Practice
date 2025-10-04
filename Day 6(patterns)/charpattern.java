// printing the star pattern
import java.util.*;

public class charpattern
{
    public static void main(String[] args)
    {
        char ch = 'A';
        for(int line =1; line<=4; line++)
        {
            for(int chars=1; chars<=line; chars++)  // for one line
            {
                System.out.print(ch+ " ");
                ch++;
            }
            System.out.println();
        }
    }
}


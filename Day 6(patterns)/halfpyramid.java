// printing the star pattern
import java.util.*;

public class halfpyramid
{
    public static void main(String[] args)
    {
        for(int line =1; line<=4; line++)
        {
            for(int i=1; i<=line; i+=1)  // for one line
            {
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}


// printing the star pattern
import java.util.*;

public class invertedstar
{
    public static void main(String[] args)
    {
        int n =4;
        for(int line =1; line<=n; line++)
        {
            for(int star=1; star<=n-line+1; star++)  // for one line
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}


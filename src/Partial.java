import java.util.Arrays;
import java.util.List;

public class Partial {

    public static void main(String args[])
    {
        List<String> a = Arrays.asList("I am a tomato", "I am a tomato but better");

        for(int i=0;i<a.size();i++)
        {
            if(a.get(i).contains("I am a tomato"))
            {

                System.out.println("lol: "+a.get(i));
            }
            else
            {
                System.out.println("meh");
            }
        }

    }
}

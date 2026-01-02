import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class FindFirst {

    public static void main(String args[])
    {

/*        Predicate<Integer> predicate = i -> (i < 18);
        List list = new ArrayList<>();

        list.add(false);
        list.add(null);
        list.add(true);

       Optional val = list.stream().filter(e -> e.equals(predicate.test(10))).findFirst();

       System.out.println(val);*/

        String s1 = "ahmed";
        //String s2 = s1.replace('a', 'A');
        String s3 = "ahmed".replace('h','H');
        System.out.println(s3.hashCode());
        System.out.println(s1.hashCode());
        //System.out.println(s2 == s3);


    }
}

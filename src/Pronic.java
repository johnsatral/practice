import java.util.ArrayList;
import java.util.List;

public class Pronic {

    private boolean isPronic(int num)
    {
        if(num == 0)
        {
            return true;
        }
        List<Integer> list = new ArrayList<>();
        for(int i = 1; i<=num; i++)
        {
            if(num%i == 0)
            {
                list.add(i);
            }
        }
        for(int i = 0;i< list.size()-1;i++)
        {
            if((list.get(i+1) - list.get(i) == 1) &&(list.get(i)*list.get(i+1) == num))
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        Pronic p = new Pronic();
        System.out.println(p.isPronic(2));
    }
}

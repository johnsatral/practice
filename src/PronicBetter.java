public class PronicBetter {


    private boolean isPronic(int num)
    {
        for(int i = 0; i*(i+1)<=num; i++)
        {
            if(i*(i+1)==num)
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        PronicBetter b = new PronicBetter();
        System.out.println(b.isPronic(1));
    }
}

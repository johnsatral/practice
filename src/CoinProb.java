import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoinProb {

    public static int coinChange(int total, List<Integer> coins) {

        List<Integer> totalList = new ArrayList();
        int cnt = 0;
        while(total != 0)
        {
            List<List<Integer>> listOfList = new ArrayList<>();

            for (Integer coin : coins) {
                int quo = total / coin;
                int rem = total % coin;
                listOfList.add(Arrays.asList(coin, quo, rem));

            }

            listOfList.removeIf(inner -> inner.get(1) - inner.get(2) < 0);

            int first = 0, firstNum = 0, firstTotal, difference = 0;
            if(listOfList.size()>1)
            {
                for(int i=0; i<listOfList.size()-1;i++)
                {
                    if(listOfList.get(i).get(1) < listOfList.get(i+1).get(1))
                    {
                        first = listOfList.get(i).get(1);
                        firstNum = listOfList.get(i).get(0);
                    }
                    else
                    {
                        first = listOfList.get(i+1).get(1);
                        firstNum = listOfList.get(i+1).get(0);
                    }
                }
            }
            else
            {
                first = listOfList.get(0).get(1);
                firstNum = listOfList.get(0).get(0);
            }


            firstTotal = first * firstNum;

            totalList.add(first);
            if (firstTotal != total) {
                difference = total - firstTotal;
            }

            total = difference;
            cnt++;

            if(cnt > 3)
            {
                break;
            }
        }

        if(cnt > 2)
        {
            return -1;
        }

        int sum = 0;
        for (int i : totalList)
            sum = sum + i;

        return sum;
    }

    public static void main(String[] args)
    {
        List inti = Arrays.asList(1,6,10);
        System.out.println(CoinProb.coinChange(12, inti));
    }
}

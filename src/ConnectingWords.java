public class ConnectingWords {

    public static String connectWords(String[] wordsArray) {

        StringBuilder concatiOne = new StringBuilder();

        int l = 0;
        while(l!= wordsArray.length)
        {
            concatiOne.append(wordsArray[l]);
            l++;
        }
        StringBuilder concati = new StringBuilder();
        concati.append(wordsArray[0]);

        int arrayLength = wordsArray.length - 1;

        while(arrayLength != 0)
        {
            for(int n = 1; n < wordsArray.length; n++)
            {
                if(concati.charAt(concati.length()-1) == wordsArray[n].charAt(0))
                {
                    concati.append(wordsArray[n]);
                    break;
                }
            }
            arrayLength--;
        }
        if(concati.length()<concatiOne.length())
        {
            for (String s : wordsArray) {
                if (!concati.toString().contains(s)) {
                    concati.append(" ").append(s);
                }
            }
        }

        return concati.toString();
    }

    public static void main(String[] args)
    {
        String[] arr = {"cat", "rat", "lion"};
        //String[] arr = {"apple", "tiger", "elephant", "rabbit"};
        System.out.println(ConnectingWords.connectWords(arr));

    }

}

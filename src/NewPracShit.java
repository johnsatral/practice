class NewPracShit
{

    public static boolean anyPalindrome(Object o)
    {
        boolean isPalindrome = false;
        //if string
        if(o instanceof String)
        {
            StringBuilder word =  new StringBuilder(o.toString());
            if(word.toString().equals(word.reverse().toString()))
            {
                isPalindrome = true;
            }

        }
        if(o instanceof Integer)
        {
            StringBuilder intWord = new StringBuilder(String.valueOf(o));
            if(intWord.reverse() == intWord)
            {
                isPalindrome = true;
            }
        }

        return isPalindrome;
    }

    public static void main(String args[])
    {
        System.out.println("is this shit a palindrome: "+anyPalindrome("nitin"));
    }
}
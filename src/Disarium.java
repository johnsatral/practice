public class Disarium {

    public static String isDisarium(int number) {
        int val=0;
       for(int i=0; i<String.valueOf(number).length(); i++)
       {
           int j = (i+1);
           int adder = 1;
           while(j!=0)
           {
               adder = adder * Integer.parseInt(String.valueOf(String.valueOf(number).charAt(i)));
               j--;
           }
           val = val + adder;
       }
       if(val == number)
       {
           return "Yes";
       }
        return "No";
    }

    public static void main(String args[])
    {
        Disarium.isDisarium(1306);

    }
}

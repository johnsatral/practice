class Immuty {

  public static void main(String[] args)
  {
      String p = "hello";
      p = "pikachu";
      System.out.println(p);// p is reference, hence p will be pikachu now, but hello still exists in the string pool.

      String a = "hoi";
      String b = new String("hoi");
      System.out.println(a==b);
      System.out.println(a.equals(b));
  }
}

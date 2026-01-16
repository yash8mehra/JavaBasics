class StringEqual {
  public static void main(String[] args)
  {
    String a = new String("test");
    String b = new String("test");
    System.out.println(a == b); // false
    System.out.println(a.equals(b)); //true
  }
}

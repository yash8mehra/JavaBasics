public class ArrayExample {
  public static void main(String[] args) {
    int[] squares = new int[10];
    for (int i = 0; i < squares.length; ++i) {
      squares[i] = i * i;
    }
    for (int square : squares) {
      System.out.println(square);
    }
  }
}

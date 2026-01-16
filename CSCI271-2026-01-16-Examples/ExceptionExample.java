public class ExceptionExample {
    public static void main(String[] args) {
        try 
        {
            System.out.print("Im going to crash now!");
            throw new RuntimeException("a problem was found");
        }
        catch (RuntimeException e)
        {
            System.out.println(e.getMessage()); // prints out our string
        }
        System.out.println("Program continues..."); // this will never happen
    }
}

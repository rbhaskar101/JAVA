import java.util.Scanner;
public class Input {
    public static void main (String []args)
    {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter First Number For Addition");
      int a=sc.nextInt();
      System.out.println("Enter Second Number For Addition");
      int b=sc.nextInt();
      int result=a+b;
      System.out.println("Sum of Two number of a and b is = "+result);
      sc.nextLine();
      System.out.println("Enter some line of words");
      String st=sc.nextLine();
      System.out.println(st);
      System.out.println("Enter one word");
      String st1=sc.next();
      System.out.println(st1);
      sc.close();
    }
}

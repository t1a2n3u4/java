// in order to usw the object of scanner , we need to import   java.util.Scanner package
// varoius input types using scanner ---- nextling(), nextInt(),  next() 
 import java.util.Scanner;
 public class userInput{
  public static void main(String[]args)
{
  Scanner sc = new Scanner(System.in);
    System.out.println("enter age ");

  int age = sc.nextInt();
  System.out.println("your age is :"+ age);
  sc.close();
} }
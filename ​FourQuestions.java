import java.util.Scanner;

public class FourQuestions {
public static void main(String[] args) {
  Scanner input = new Scanner(System.in);

  System.out.println("What is your name?");
  String name = input.nextLine();

  System.out.println("How old are you?");
  String age = input.nextLine();

 System.out.println("Where are you from?");
 String country = input.nextLine();

 System.out.println("What do you like to do in your free time?");
 String freeTime = input.nextLine();

        input.close();
    }
}








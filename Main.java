import java.util.Scanner;
public class Main {

    //logical operators
    // && = and .. all conditions must be true so it can work

    // || = or    .. if atleast one condition is true it will execute/work/compile

    // ! = not .. gives u the opposite of a condition like if sum true it changes to false vice versa..

    public static void main(String[] args){

       Scanner scanner = new Scanner(System.in);


       String name;
       System.out.print("Enter your new username");
       name = scanner.nextLine();

       if(name.length() < 4 || name.length() > 12){

           System.out.println("username must be between 4-12 characters:   ");
       }

       else if(name.contains("") || name.contains("_")){

           System.out.println("Username must not contain spaces or underscores");


       }

       else{
           System.out.println("welcome " + name);
       }

       scanner.close();



    }
}

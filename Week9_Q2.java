import java.util.Scanner;

public class Week9_Q2 {
    public static void main(String[]args)
    { 
        System.out.println("Enter your first name: ");
        Scanner name = new Scanner(System.in);
        String yourName = name.nextLine();
        printName(yourName);

    }
    public static void printName(String fname)
    {
        String firstName = fname;
        String lastName = " Johnson";
        System.out.println("Your full name is: "+firstName+lastName);
        
    }

}

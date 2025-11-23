import java.util.Scanner;
public class Week9_Q4 {
    public static void main(String[]args)
    {
        System.out.println("What is your age: ");
        Scanner age = new Scanner(System.in);
        int userAge = age.nextInt();
        checkAge(userAge);

    }
    public static void checkAge(int userage)
    {
        if(userage<18)
        {
            System.out.println("Access Denied!\nYou are not old enough.");
        }
        else
        {System.out.println("Access Granted!\nYou are old enough.");}
    }
    
}

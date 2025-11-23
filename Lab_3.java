import java.util.Scanner;    
public class Lab_3 {
    public static void main(String[] args)
   /*  {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the marks: ");
        int marks = s.nextInt();

        if(marks>=80){
            System.out.println("Grade is: A+");}
        else if(marks>=60 && marks<80){
            System.out.println("Grade is: B");}
        else if(marks>=50 && marks<60){
            System.out.println("Grade is:C");}
        else{System.out.println("You did not pass.");}
        
    } */
    

    {
        Scanner d = new Scanner(System.in);
        System.out.println("Enter the day:");
        char day = d.next().charAt(0);
        switch(day){
            case 'm':
              System.out.println("Today is Monday");
              break;
            case 't':
              System.out.println("Today is Tuesday");
              break;
            case 'w':
              System.out.println("Today is Wednesday");
              System.out.println("Today is Thursday");
              break;
            case 'f':
              System.out.println("Today is Friday");
              break;
            default:
              System.out.println("It's the WEEKEND!");
            
        }
    }
   /* {
        int summ = 0;
        int i;
        for (i=0; i <= 10 ; i++){
            summ = summ + i;
        }
        System.out.println(summ);
    } */
}


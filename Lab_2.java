public class Lab_2 {
    public static void main(String args[]){
         int x = 7;
        double y; //Define the data type of the variable before assigning a value
        y = x;
        System.out.println(y);

        double a = 7.0;//Or define the data type and assign value on the same line
        int b;
        b = (int)a;
        System.out.println(b);

        char A = 'A';
        int B;
        B = (int) A;
        System.out.println(B);
        //If, else and else if statements for conditions
        int marks = 45;
        if (marks >= 90){
            System.out.println("Your Grade: A+");
        }
        else if(marks>= 80 && marks<90){
            System.out.println("Your Grade: A");
        } 
        else if(marks>= 60 && marks<80){
            System.out.println("Your Grade: B");
        }
        else if(marks>= 50 && marks<60){
            System.out.println("Your Grade: C");
        }
        else{
            System.out.println("Sorry you failed.");
        } 
    //Using the Switch-Case Statement for conditions
      int day = 6;
      switch(day){
        case 1:
          System.out.println("Today is Monday");
          break;
        case 2:
          System.out.println("Today is Tuesday");
          break;
        case 3:
          System.out.println("Today is Wednesday");
          break;
        case 4:
          System.out.println("Today is Thursday");
          break;
        case 5:
          System.out.println("Today is Friday");
          break;
        default:
          System.out.println("It's the WEEKEND!");

      }


    }
    
}

import java.util.Scanner;
public class Lab_4{
    public static void main(String[]args){
        int[]markArray = new int [5];
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your marks:");
        for (int i=0; i<markArray.length;i++){
            markArray[i] = s.nextInt();
        }
        System.out.println("The subject marks are:\n");
        for(int i = 0; i<markArray.length; i++){
            System.out.println("Subject "+(i+1)+":"+markArray[i]);
        } 
       int total = 0;
       for(int i=0; i<markArray.length;i++){
        total+=markArray[i];
       }
       System.out.println("The sum of the subject marks is: "+ total);
       Scanner t = new Scanner(System.in);
       System.out.println("Enter your 1st number: ");
       int a = t.nextInt();
       System.out.println("Enter your 2nd number: ");
       int b = t.nextInt();

       int total2 = numSum(a,b);
       System.out.println("Sum of your two numbers is: " + total2);
}
    public static int numSum (int a, int b){
        int summ = a + b;
        return summ; 
    }

}
    
public class Lec_7_Fibonacci {
    public static void main(String[]args)
    {
         int first,second,next;
        first = 0;
        second = 1;
        System.out.println(first);
        System.out.println(second);
        for (int i=0;i<=10;i++)
        {
            next = first + second;
            first = second;
            second = next;
            System.out.println(next);
        }
    }

}

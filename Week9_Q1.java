public class Week9_Q1 {
    public static void main(String[]args)
    {
        double joinDouble = addUp(5,6.5);
        int joinCharInt = conCat('A', 1);
        System.out.println(joinDouble);
        System.out.println(joinCharInt);


    }
    
    public static double addUp(int x0,double y0)
    {
        double first = x0;
        double second =  y0;
        double addInt = first + second;

        return addInt;
    }
    public static int conCat(char a, int b)
    {
        int c = a;
        int d = b;

        return c+d;

    }
    

}

public class Week9_Q3 {
    public static void main(String[]args)
    {
        int sumInt = sumUp(55,80);
        double sumDouble = sumUp(77.23,8.45);
        System.out.println("Integer sum is: "+sumInt);
        System.out.println("Double sum is: "+sumDouble);
    }
    public static int sumUp(int a, int b)
    {
        int c = a + b;
        return c;
    }
    public static double sumUp(double x, double y)
    {
        double z = x + y;
        return z;
    }
}

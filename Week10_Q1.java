class Arithmetics
{
    public int AddInt(int a, int b)
    {
        int c = a + b;
        return c;
    }

    public int SubInt(int x, int y)
    {
        int z = x - y;
        return z;
    }
}

class CreateObj
{
    public static void main(String[]args)
    {
        Arithmetics a1 = new Arithmetics();
        int total = a1.AddInt(80,50);
        Arithmetics a2 = new Arithmetics();
        int diff = a2.SubInt(350,90);
        Arithmetics a3 = new Arithmetics();
        int sumUp = a3.AddInt(750,90);

        System.out.println("First sum is: "+total);
        System.out.println("First difference is: "+diff);
        System.out.println("Second sum is: "+sumUp);

    }
}

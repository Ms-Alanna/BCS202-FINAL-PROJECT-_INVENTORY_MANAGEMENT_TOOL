class CreateCon
{
    int x;
    int y;
    public CreateCon()
    {
        x = 40;
        y = 75;
    }

    public CreateCon(int a, int b)
    {
        x = a;
        y = b;
    }
}
class CallCon
{
    public static void main (String[]args)
    {
        CreateCon c1 = new CreateCon();
        CreateCon c2 = new CreateCon(10,15);
        System.out.println("First Value: "+c1.x);
        System.out.println("Second Value: "+c1.y);
        System.out.println("Changed Value 1: "+c2.x);
        System.out.println("Changed Value 2: "+c2.y);
    }
}

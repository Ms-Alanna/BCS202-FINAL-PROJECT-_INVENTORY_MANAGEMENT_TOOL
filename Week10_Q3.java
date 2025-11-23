class MakePrivate
{
    private int x;
    private int y;
    
    private int multiple(int k, int r)
    {
        int z = k * r;
        return z;
    }

    public void setX(int x)
    {
        this.x = x;
    }
    public void setY(int y)
    {
        this.y = y;
    }

    public int getX()
    {return x;}
    
    public int getY()
    {return y;}

    public void display()
    {
        int h = multiple(x,y);
        System.out.println("Multiplication result is: "+ h);
    }
}

class UsePrivate
{
    public static void main (String[]args)
    {
        MakePrivate obj = new MakePrivate();
        obj.setX(40);
        obj.setY(20);
        obj.display(); //No need to add S.O.P again cause the function already displays

    }
}

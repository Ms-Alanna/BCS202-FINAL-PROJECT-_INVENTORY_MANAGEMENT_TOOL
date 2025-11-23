class Attributes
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
        Attributes[] a1=new Attributes[3];
        for(int i=0;i<3;i++)
        {
            a1[i]=new Attributes();
        }
        
    }
}



class A
{
    private int a = 12;

    public A()
    {
       System.out.println("Non-parameterized constructor");
    }
}

class B
{
    public static void main(String[] args) {
        A a = new A();

    }
}
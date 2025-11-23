public class Linear_Search_v1
{
    public static void main(String[]args)
    {
        int[]array={2,6,3,9,13,5};
        int item=10;
        boolean present=false;
        for(int element : array)
        {
            if(element==item)
            {
                present=true;
                System.out.println("Item found!");
                break;
            }
        }
        if(present==false)
        {
            System.out.println("Item not found");
        }
    }
}

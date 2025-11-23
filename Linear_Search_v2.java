public class Linear_Search_v2
{
    public static void main(String[]args)
    {
        int[]array={2,6,3,9,13,5};
        int item=5;
        boolean present=false;
        for (int i=0;i<array.length;i++)
        {
            if(array[i] == item)
            {
                present = true;
                System.out.println("Item found at index "+i);
                break;
            }
        }
        if (present==false)
        {
            System.out.println("Item not found");
        }
    }

}
    


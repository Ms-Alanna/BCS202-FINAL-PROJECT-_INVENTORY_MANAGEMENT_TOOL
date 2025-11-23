public class Linear_Search_v3
{
    public static void main(String[]args)
    {
        int i = 0;
        boolean present = false;
        int[]array={2,6,3,9,13,5};
        int item=18;
        while(i<array.length && present == false)
        {
            if (array[i] == item)
            {
                present = true;
                System.out.println("Item found at index "+i);
            }
            i++;
            
        }
        if(present==false)
        {
            System.out.println("Item not found");
        }

    }
    
}

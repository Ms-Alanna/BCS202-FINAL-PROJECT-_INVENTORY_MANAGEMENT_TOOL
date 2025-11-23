public class Binary_Search 
{
    public static void main(String[]args)
    {
        int[]array={2,4,6,7,10};
        int item=55;
        int first=0;
        int last=array.length-1;
        boolean present=false;
        while(first<=last)
        {
            int mid = (first+last)/2;
            if(item==array[mid])
            {
                System.out.println("Item found");
                present=true;
                break;
            }
            else if(item<array[mid])
            {
                last=mid-1;
            }
            else if(item>array[mid])
            {
                first=mid+1;
            }
        }
        if(present==false)
        {
            System.out.println("Item not found");
        }

          
    }
    
}

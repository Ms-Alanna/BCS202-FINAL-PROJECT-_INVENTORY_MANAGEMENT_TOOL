import java.util.Arrays;
public class Selection_Sort 
{
    public static void main(String[]args)
    {
        int[] array={29,7,18,12,4,2,15};
        for(int i=0;i<array.length-1;i++)
        {
            int currMin=array[i];
            int minIndex=i;
            for(int j=i+1;j<array.length;j++)//to check the unsorted part of the array
            {
                if(array[j]<currMin)//compare all elements in the unsorted part to the current min
                //any number less than the current min will then become the new minimum
                {
                    currMin=array[j];
                    minIndex=j;
                }
      
            }

            if(minIndex!=i) //if the inner loop found a new minimum, then it swaps
            {
               int temp = array[i];
               array[i]=array[minIndex];
               array[minIndex]=temp;

            }  
        }
     System.out.println(Arrays.toString(array));
    }
    
}
 
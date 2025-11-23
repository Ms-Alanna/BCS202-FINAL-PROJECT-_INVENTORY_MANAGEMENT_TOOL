public class MinMax
{
    public static void main (String [] args){
        int[]myarray = {6,15,8,45,3,22};
        int min = myarray[0];
        int max = myarray[0];
        for(int i=1;i<myarray.length;i++)
        {
            if(myarray[i]<min)
            {
                min=myarray[i];
            }
            else if(myarray[i]>max)
            {
                max = myarray[i];
            }
            
        }
        System.out.println("Minimum number is "+ min);
        System.out.println("Maximum number is "+ max);

    }       
    
}

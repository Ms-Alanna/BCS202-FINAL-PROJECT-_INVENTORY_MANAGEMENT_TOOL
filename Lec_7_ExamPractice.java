public class Lec_7_SumAvgFact 
{
    public static void main(String[] args)
    { 
        double total , num;
        total = 0;
        num = 0;
        for(int i=1;i<=10;i++)
        { total = total + i;
            num = num + 1;
        }
        
        double avg;
        avg = total/num;
        System.out.println("Sum is = " + total);
        System.out.println("Average is = " + avg);

         int fact;
        fact = 1;
        for (int i = 1; i <= 5; i++)
        {
            fact = fact *i;
        }
        System.out.println(fact);
    }
}

    
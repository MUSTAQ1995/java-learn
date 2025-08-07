public class Loop
{
    public static void main(String a[])
    {
        // Neste while loop
        // int i = 1;
        
        // while(i <= 5)
        // {
        // System.out.println("somthing  "  +  i);
        // i++;
        // int j = 1;
        // while(j <= 3){
        //     System.out.println("This is Another Print " + j);
        //     j++;
        // }
        // }
        // System.out.println("Out side of the loop " +  i);

        // Do while loop:


        // int i = 6;
        // {
        //     do
        //     {
        //         System.out.println("The Result " + i);
        //         i++;
        //     }
        //     while(i <=4);
        // }

        // For loop:


        for(int i = 0; i<=4; i++)
        {
            System.out.println("Number Print: " + i);
            for(int j = 1; j<=9; j++)
            {
                System.out.println("  " + (j+8) + " - " + (j+9));
            }
        }
        
    }
}
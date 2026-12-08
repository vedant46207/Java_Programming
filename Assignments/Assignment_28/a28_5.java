import java.util.Scanner;

class Display{
    void MultiplesOf11(int arr[],int iLength)
    {
        int iCnt =0;
        for(iCnt =0;iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt ]%11 == 0)
            {
                System.out.print(arr[iCnt]+"\t");
            }
        }
    }
}
public class a28_5
{
    public static void main(String A[])
    {
        int iSize=0;
        int arr[] = null;
        int iCnt =0;

        Scanner scanner  = new Scanner (System.in);
        Display aobj = new Display();
        
        System.out.println("Enter size :");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();

        }
        else{
            System.err.println("Invalid Input");
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt =0;iCnt <= iSize-1;iCnt++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else
            {
                System.err.println("Invalid Input ");
                return ;
            }
        }

        System.out.println("Entered multiples of 11 are :");
        aobj.MultiplesOf11(arr, iSize);


    }
}
/*
Enter size :
5
Enter elements :
10
22
34
44
34
Entered multiples of 11 are :
22  44

*/
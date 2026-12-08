import java.util.Scanner;

class Display
{
    void DivBy5(int arr[], int iLength)
    {
        int iCnt =0;
        for(iCnt =0; iCnt < iLength; iCnt++)
        {
            if(arr[iCnt ]%5 == 0){
                System.out.print(arr[iCnt]+"\t");
            }
        }
        System.out.println();
    }
}
public class a28_2 
{
    public static void main(String a[])
    {
        int iCnt =0;
        int iSize =0;
        int arr[] = null;

        Scanner scanner = new Scanner(System.in);
        Display dobj = new Display();


        System.out.println("Enter size :");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();
        }
        else
        {
            System.err.println("Invalid Input");
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else{
                System.err.println("Invalid Input");
                return ;
            }
        }

        dobj.DivBy5(arr, iSize);
    }
}
/*
Enter size :
5
Enter elements :
10
20
43
31
40
10	20	40	
▲ Assignment_28 main › 
*/
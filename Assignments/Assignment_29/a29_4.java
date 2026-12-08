import java.util.Scanner;

class Check
{
    int frequency11(int arr[], int iLength)
    {
        int iCnt =0;
        int iCount =0;
        for(iCnt =0; iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt] == 11 ){
                iCount ++;
            }
        }
        return iCount;
    }
}
public class a29_4
{
    public static void main(String A[])
    {
        int iSize =0;
        int iCnt =0;
        int iRet = 0;
        int arr[] = null;

        Scanner scanner = new Scanner (System.in);
        Check cobj = new Check();


        System.out.println("Enter size : ");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();
        }
        else{
            System.err.println("Invalid Input");
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements: ");
        for(iCnt = 0; iCnt <= iSize -1; iCnt ++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt ] = scanner.nextInt();

            }
            else
            {
                System.err.println("Invalid Input");
                return;
            }
        }

        iRet = cobj.frequency11(arr, iSize);
        System.out.println("11 occurs "+iRet + " times");

        scanner.close();
    }
}
/*
Enter size : 
5
Enter elements: 
11
24
11
54
85 
11 occurs 2 times
*/
import java.util.Scanner;

class CheckFreq
{
    int checkNo(int arr[], int iLength, int iNo)
    {
        int iCnt =0;
        int iCount =0;
        for(iCnt =0; iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt] == iNo) iCount++;
        }
        return iCount ;
    }
}
public class a29_5
{
    public static void main(String A[])
    {
        int iSize =0;
        int iCnt =0;
        int arr[] = null;
        int iRet =0;

        int iValue =0;


        Scanner scanner = new Scanner(System.in);
        CheckFreq cobj = new CheckFreq();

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
        for(iCnt =0; iCnt<= iSize-1; iCnt ++)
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

        System.out.println("Enter elements you want to search :");
        if(scanner.hasNextInt())
        {
            iValue = scanner.nextInt();

        }
        else
        {
            System.err.println("Invalid Input");
            return;
        }

        iRet = cobj.checkNo(arr, iSize, iValue);

        System.out.println(iValue + " occurs "+ iRet+ " times");
        scanner.close();

    }
}
/*
Enter size :
6
Enter elements :
12
56 
23
12
64
78
Enter elements you want to search :
12
12 occurs 2 times
*/

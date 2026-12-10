import java.util.Scanner;

class check
{
    boolean checkNo(int arr[], int iLength, int iNo)
    {
        boolean bflag = false;
        int iCnt =0;
        for(iCnt = 0;iCnt <= iLength-1 ;iCnt ++)
        {
            if(arr[iCnt] == iNo){
                bflag = true;
                break;
            }
        }
        return bflag;
    }
}
public class a30_1
{
    public static void main(String A[])
    {
        int iSize =0;
        int arr[] = null;
        int iCnt =0;
        boolean bRet = false;
        int iValue = 0;

        Scanner scanner = new Scanner (System.in);
        check cobj = new check();

        System.out.println("Enter size :");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();

        }
        else{
            System.err.println("Invalid Input ");
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements :");

        for(iCnt = 0;iCnt <= iSize-1; iCnt ++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else
            {
                System.err.println();
                return;
            }
        }

        System.out.println("Enter element to search :");
        if(scanner.hasNextInt())
        {
            iValue = scanner.nextInt();

        }
        else{
            System.err.println("Invalid Input ");
            return;
        }

        bRet = cobj.checkNo(arr, iSize, iValue);
        if(bRet == true ) System.out.println("TRUE");
        else System.out.println("FALSE");

        scanner.close();


    }   
}

/*
Enter size :
6
Enter elements :
12
35
64
23
5
1
Enter element to search :
12
TRUE
*/
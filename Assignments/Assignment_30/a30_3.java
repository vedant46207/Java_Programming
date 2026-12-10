import java.util.Scanner ;


class check{
    int index(int arr[], int iLength, int iNo)
    {
        int iCnt =0;
        int index = -1;
        for(iCnt = 0;iCnt <= iLength-1; iCnt ++)
        {
            if(arr[iCnt] == iNo)
            {
                index = iCnt;
            }
        }
        return iCnt ;
    }
}
public class a30_3
{
    public static void main(String A[])
    {
        int iSize = 0;
        int iCnt =0;
        int arr[] = null;
        int iRet =0;
        int iValue =0;

        Scanner scanner =new Scanner(System.in);
        check cobj =new check();

        System.out.println("Enter size ");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();

        }
        else 
        {
            System.err.println("Invalid Input");
            return;
        }

        System.out.println("Enter element you want to search :");
        if(scanner.hasNextInt())
        {
            iValue = scanner.nextInt();

        }
        else 
        {
            System.err.println("Invalid Input");
            return;
        }

        arr= new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt = 0;iCnt <= iSize -1; iCnt ++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else
            {
                System.err.println("Invalid Input");
                return;
            }
        }

        iRet = cobj.index(arr, iSize, iValue);
        if(iRet < 0)
        {
            System.out.println("element not present among entered elements ");
        }
        else
        {
            System.out.println("entered element present at index : "+iRet);
        }

        scanner.close();

    }
}

/*
Enter size 
6
Enter element you want to search :
11
Enter elements :
11
24
12
55
64 
11
entered element present at index : 5
*/
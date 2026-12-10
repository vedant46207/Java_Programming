import java.util.Scanner ;


class check{
    int index(int arr[], int iLength, int iNo)
    {
        int iCnt =0;
        for(iCnt = 0;iCnt <= iLength-1; iCnt ++)
        {
            if(arr[iCnt] == iNo)
                break;
        }
        return iCnt ;
    }
}
public class a30_2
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
        System.out.println("the element is present at index :"+iRet);

        scanner.close();

    }
}

/*
Enter size 
5
Enter element you want to search :
12
Enter elements :
35
3
54
12
35
the element is present at index :3
*/
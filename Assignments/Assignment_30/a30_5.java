import java.util.Scanner;

class check
{
    int productOdd (int arr[], int iLength)
    {
        int P = 1;
        int iCnt =0;
        for(iCnt =0;iCnt <= iLength-1; iCnt ++)
        {
            if(arr[iCnt ]%2 != 0)
            {
                P = P * arr[iCnt];
            }
        }
        return P;
    }
}
public class a30_5
{
    public static void main(String A[])
    {
        int iSize =0;
        int arr[] = null;
        int iCnt =0;
        int iRet =0;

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
        iRet = cobj.productOdd(arr, iSize);
        System.out.println("Product of odd elements is : "+iRet);


        scanner.close();


    }   
}

/*
Enter size :
6
Enter elements :
1
2
3
4
5
6
Product of odd elements is : 15
*/
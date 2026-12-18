import java.util.Scanner;

class check 
{
    int Largest(int arr[], int iLength)
    {
        int iLargest =arr[0];
        int iCnt =0;
        for(iCnt =0;iCnt <= iLength -1;iCnt ++)
        {
            if(arr[iCnt] >= iLargest)
                iLargest= arr[iCnt];
        }
        return iLargest;
    }
}
public class a31_1
{
    public static void main(String A[]) {
        int iSize =0;
        int arr[] = null;
        int iCnt =0;
        int iRet =0;

        Scanner scanner = new Scanner(System.in);
        check cobj = new check();


        System.out.println("Enter Size :");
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
        for(iCnt = 0; iCnt <= iSize -1;iCnt ++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();
            }
            else{
                System.err.println("Invalid Input");
                return;
            }
        }

        iRet = cobj.Largest(arr, iSize);
        System.out.println("Largest : " +iRet);

        scanner.close();


    }
}
/*
Enter Size :
5
Enter elements :
124
35
31
356
35
Largest : 356
▲ Assignment_31 main › 
*/
import java.util.Scanner;

class Check
{
    boolean check11(int arr[], int iLength)
    {
        int iCnt =0;
        boolean bFlag = false;
        for(iCnt =0; iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt] == 11 ){
                bFlag = true;
            }
        }
        return bFlag;
    }
}
public class a29_3
{
    public static void main(String A[])
    {
        int iSize =0;
        int iCnt =0;
        boolean bRet = false;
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

        bRet = cobj.check11(arr, iSize);
        if(bRet == true) System.out.println("11 is present");
        else System.out.println("11 is not present");
        scanner.close();
    }
}
/*
Enter size : 
5
Enter elements: 
11
23
53
66
23
11 is present
▲ Assignment_29 main › java a29_3.java
Enter size : 
5
Enter elements: 
35 
79
86
37
32
11 is not present
*/
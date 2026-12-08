import  java.util.Scanner;

class Arithmatic
{
    int Difference(int arr[], int iLength)
    {
        int iDifference =0;
        int iEven =0;
        int iOdd =0;
        int iCnt =0;

        for(iCnt =0 ; iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt]%2 ==0){
                iEven = iEven + arr[iCnt];
            }
            else{
                iOdd = iOdd +arr[iCnt];

            }
        }
        iDifference = iEven - iOdd;

        return iDifference;
    }
}
public class a28_1
{
    public static void main(String a[])
    {   
        Scanner scanner = new Scanner (System.in);
        Arithmatic aobj = new Arithmatic();

        int iSize =0;
        int iCnt =0;
        int iRet =0;

        int arr[] = null;

        System.out.println("Enter size :");

        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();
        }
        else{
            System.err.println("Invalid Input ");
            scanner.close();
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt =0; iCnt <= iSize-1; iCnt++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else 
            {
                System.err.println("Invalid Input ");
                scanner.close();
                return;
            }
        }

        iRet = aobj.Difference(arr, iSize);
        System.out.println("Difference of even and odd elements is : "+ iRet);



    }
}
/*
Enter size :
4
Enter elements :
10
20
23
43
Difference of even and odd elements is : -36
*/
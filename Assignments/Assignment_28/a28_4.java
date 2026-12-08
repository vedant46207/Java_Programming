
import java.util.Scanner;

class Arithmatic
{
    void ElementsDivBy3and5(int arr[], int iLength)
    {
        int iCnt = 0;

        for(iCnt = 0; iCnt <= iLength-1; iCnt++)
        {
            if(arr[iCnt] % 15 == 0)
            {
                System.out.print(arr[iCnt] + "\t");
            }
        }
    }
}

public class a28_4
{
    public static void main(String a[])
    {
        Scanner scanner = new Scanner(System.in);
        Arithmatic aobj = new Arithmatic();

        int iSize = 0;
        int iCnt = 0;
        int arr[] = null;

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

        for(iCnt = 0; iCnt <= iSize-1; iCnt++)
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
        System.out.println("Elements Divsible by 3 and 5 are : ");
        aobj.ElementsDivBy3and5(arr, iSize);
        System.out.println();
    }
}
/*
Enter size :
5
Enter elements :
10
15
30
34
45
Elements Divsible by 3 and 5 are : 
15	30	45	
*/
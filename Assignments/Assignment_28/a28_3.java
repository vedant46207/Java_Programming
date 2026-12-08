import java.util.Scanner;


class Arithmatic
{
    void elementsDivBy5andEven(int arr[], int iLength)
    {
        int iCnt =0;
        for(iCnt =0; iCnt <= iLength -1 ; iCnt++)
        {
            if(arr[iCnt ]%10 == 0)
            {
                System.out.print(arr[iCnt]+ "\t");
            }
        }
    }
}

public class a28_3
{
    public static void main(String a[])
    {
        int iSize =0;
        int iCnt =0;
        int arr[] = null;

        Scanner scanner = new Scanner (System.in);
        Arithmatic aobj = new Arithmatic();


        System.out.println("Enter size :");
        if(scanner.hasNextInt())
        {
            iSize = scanner.nextInt();

        }
        else {
            System.err.println("Invalid Input ");
            return;
        }

        arr = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt =0; iCnt <= iSize-1; iCnt ++)
        {
            if(scanner.hasNextInt())
            {
                arr[iCnt] = scanner.nextInt();

            }
            else
            {
                System.err.println("Invalid Input ");
                return;
            }

        }

        aobj.elementsDivBy5andEven(arr, iSize);
        System.out.println();



    }
}
/*
Enter size :
5
Enter elements :
10
20
30
43
35
10	20	30	
*/

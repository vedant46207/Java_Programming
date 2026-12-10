import java.util.Scanner ;


class check{
    void inRange(int arr[], int iLength, int iStart, int iEnd)
    {
        int iCnt =0;
        for(iCnt =0; iCnt <= iLength-1; iCnt ++)    
        {
            if(arr[iCnt ] >= iStart && arr[iCnt] <= iEnd)
            {
                System.out.print(arr[iCnt]+"\t");
            }
        }
        System.out.println();

    }
}
public class a30_4
{
    public static void main(String A[])
    {
        int iSize = 0;
        int iCnt =0;
        int arr[] = null;
        int iStart =0;
        int iEnd =0;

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

        System.out.println("Enter start :");
        if(scanner.hasNextInt())
        {
            iStart = scanner.nextInt();

        }
        else 
        {
            System.err.println("Invalid Input");
            return;
        }
        System.out.println("Enter end :");
        if(scanner.hasNextInt())
        {
            iEnd = scanner.nextInt();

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

        cobj.inRange(arr, iSize, iStart, iEnd);

        scanner.close();

    }
}

/*
Enter size 
6
Enter start :
15
Enter end :
45
Enter elements :
10
20
30
40
50
60
20	30	40	
▲ Assignment_30 main › 
*/
import java.util.Scanner ;

class freq{
    int EvenFreq(int arr[], int iLength)
    {
        int iCount =0;
        int iCnt =0;
        for(iCnt = 0; iCnt <= iLength-1; iCnt ++)
        {
            if(arr[iCnt] %2 ==0)iCount++;
        }
        return iCount;
    }
}
public class a29_1
{
    public static void main(String a[]) {

        Scanner scanner = new Scanner(System.in);
        freq fobj = new freq();

        int iSize =0;
        int arr[] = null;
        int iCnt =0;
        int iRet =0;

        System.out.println("Enter size");
        if(scanner.hasNextInt())
        {   
            iSize = scanner.nextInt();
        }
        else{
            System.err.println("Invalid Input");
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
                System.err.println("Invalid Input");
                return;
            }

        }
        iRet = fobj.EvenFreq(arr, iSize);
        System.out.println("Frequency of even numbers among entered elements is : "+ iRet);

        scanner.close();

    }
}
/*
Enter size
5
Enter elements :
10
20
43
57
81
Frequency of even numbers among entered elements is : 2
*/
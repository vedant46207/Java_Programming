import java.util.Scanner ;

class freq{
    int DiffFreq(int arr[], int iLength)
    {
        int iCountEven =0;
        int iCountOdd =0;
        int iCnt =0;
        for(iCnt = 0; iCnt <= iLength-1; iCnt ++)
        {
            if(arr[iCnt] %2 ==0)iCountEven++;
            else iCountOdd++;
        }
        return (iCountEven-iCountOdd);
    }
}
public class a29_2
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
        iRet = fobj.DiffFreq(arr, iSize);
        System.out.println("Difference in frequency of even and off elements : "+ iRet);

        scanner.close();

    }
}
/*
▲ Assignment_29 main › java a29_2.java
Enter size
5
Enter elements :
10
20
33
51
2
Difference in frequency of even and off elements : 1
*/
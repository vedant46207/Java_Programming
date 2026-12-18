import java.util.Scanner;

class check 
{
    void Sumdigits(int arr[], int iLength)
    {
        int iCnt =0;
        int temp =0;
        int iSum =0;
        int iDigit =0;


        for(iCnt =0;iCnt <= iLength -1;iCnt ++)
        {
            temp =arr[iCnt];
            iSum = 0;
            while(temp != 0)
            {
                iDigit= temp%10;
                iSum = iSum + iDigit;
                temp = temp/10;
            }
            
            System.out.print(iSum + "\t");
        }
        System.out.println();


    }
}
public class a31_5
{
    public static void main(String A[]) {
        int iSize =0;
        int arr[] = null;
        int iCnt =0;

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

        cobj.Sumdigits(arr, iSize);

        scanner.close();


    }
}
/*
Enter Size :
5
Enter elements :
123
353
12
54
86
6	11	3	9	14	
▲ Assignment_31 main › 

*/
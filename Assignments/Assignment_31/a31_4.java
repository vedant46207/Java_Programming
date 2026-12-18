import java.util.Scanner;

class check 
{
    void threeDigit(int arr[], int iLength)
    {
        int iCount =0;
        int iCnt =0;
        int temp =0;


        for(iCnt =0;iCnt <= iLength -1;iCnt ++)
        {
            temp =arr[iCnt];
            iCount =0;
            while(temp != 0)
            {
                iCount ++;
                temp = temp/10;
            }
            
            if(iCount == 3)
            {
                System.out.println(arr[iCnt]);
                
            }
        }


    }
}
public class a31_4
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

        cobj.threeDigit(arr, iSize);

        scanner.close();


    }
}
/*
Enter Size :
5
Enter elements :
124
24
456
75
36
124
456
▲ Assignment_31 main › 
*/
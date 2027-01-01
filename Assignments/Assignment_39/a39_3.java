import java.io.*;
import java.util.*;

class FileHandling 
{
    public void Read_data (String FileName) throws IOException
    {
        File fobj = new File(FileName);

        if(fobj .exists() == false)
        {
            System.out.println("File does not exist");
            return;
        }
        else 
        {
            FileInputStream fiobj = new FileInputStream(fobj);

            int iRet =0;

            while((iRet = fiobj.read()) !=-1)
            {
                System.out.print((char)iRet);
            }

            fiobj.close();
        }

    }
}
class a39_3 
{
    public static void main(String A[]) throws IOException
    {
        Scanner scanner = new Scanner (System.in);
        FileHandling fhobj = new FileHandling();

        String FileName = null;

        System.out.println("Enter file name : ");
        FileName = scanner.nextLine();

        fhobj.Read_data(FileName);

        scanner.close();
    }
}

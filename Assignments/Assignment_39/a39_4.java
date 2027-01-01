import java.io.*;
import java.util.*;


class FileHandling 
{
    public void DisplaySize (String FileName)
    {
        File fobj = new File (FileName);

        if(fobj.exists() == false )
        {
            System.out.println("File does not exist ");
            return;
        }
        else 
        {
            long iSize =0;
            iSize = fobj.length();

            System.out.println("Size is : "+iSize +" bytes");
        }
    }
}
class a39_4 
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        FileHandling fhobj = new FileHandling();

        String FileName = null;

        System.out.println("Enter file Name : ");
        FileName = scanner.nextLine();

        fhobj.DisplaySize(FileName);

        scanner.close();
    }
}
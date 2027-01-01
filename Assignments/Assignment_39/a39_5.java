import java.io.*;
import java.util.*;


class FileHandling 
{
    public void AppendString (String FileName , String str) throws IOException
    {
        File fobj = new File(FileName);

        if(fobj.exists() == false)
        {
            System.out.println("File does no exist ");
            return;
        }
        FileOutputStream foobj = new FileOutputStream(fobj);

        byte Arr[] = str.getBytes();
        foobj.write(Arr);

        foobj.close();
        System.out.println("Data appended ");

    }

    public void Display(String FileName)        throws  IOException
    {
        File fobj = new File(FileName);

        FileInputStream fiobj = new FileInputStream(fobj);

        int iRet =0;

        while((iRet = fiobj.read())!=-1)
        {
            System.out.print((char)iRet);
        }

        fiobj.close();
        System.out.println();

    }
}
class a39_5 
{
    public static void main(String A[])         throws IOException
    {
        Scanner scanner = new Scanner (System.in);
        FileHandling fhobj = new FileHandling();

        String FileName = null;
        String str  = null;

        System.out.println("Enter file name :");
        FileName = scanner.nextLine();
        
        System.out.println("Enter a string :");
        str = scanner.nextLine();

        fhobj.AppendString(FileName, str);
        fhobj.Display(FileName);

        scanner.close();

    }
}
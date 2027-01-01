import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

class FileHandling 
{
    public void OpenFile(String FileName ) throws IOException
    {
        File fobj = new File(FileName);

        if(fobj.exists() == false)
        {
            System.out.println("File does not exist ");
        }
        else 
        {
            FileInputStream fiobj = new FileInputStream(fobj);
            System.out.println("File opened successfully ");
            fiobj.close();
        }

    }
}
class a39_1 
{
    public static void main(String A[]) throws IOException
    {
        Scanner scanner = new Scanner(System.in);
        FileHandling fhobj = new FileHandling();

        String FileName = null;

        System.out.println("Enter file name :");
        FileName = scanner.nextLine();

        fhobj.OpenFile(FileName);

        scanner.close();

    }
}
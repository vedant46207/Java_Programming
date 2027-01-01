import java.io.*;
import java.util.*;


class fileHandling 
{
    public void CreateNewFile(String fileName) throws IOException
    {
        File fobj = new File(fileName);

        if(fobj.exists() )
        {
            System.out.println("File Already exists ");
        }
        else 
        {
            fobj.createNewFile();
            System.out.println("New file created ");
        }
    }
}
class a39_2 
{
    public static void main(String A[]) throws IOException
    {
        Scanner scanner = new Scanner (System.in);
        fileHandling fhobj = new fileHandling();

        String FileName = null;
        System.out.println("Enter file Name : ");
        FileName = scanner.nextLine();

        fhobj.CreateNewFile(FileName);

        scanner.close();
    }
}
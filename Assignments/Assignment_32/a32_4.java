class pattern{
    char ch = 'A';
    int iCnt =1;

    void Characters()
    {
      if (iCnt <= 6 )
      {
        System.out.print(ch+"\t" );
        iCnt ++;
        ch++;
        Characters();
      }
    }
}

public class a32_4 {
    public static void main(String a[])
    {
        pattern pobj = new pattern();
        pobj.Characters();
        System.out.println();
    }
}
/*
▲ Assignment_32 main › java a32_4.java
A	B	C	D	E	F	
▲ Assignment_32 main › 

*/

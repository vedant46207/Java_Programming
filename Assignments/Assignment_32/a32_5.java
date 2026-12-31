class pattern{
    char ch = 'a';
    int iCnt =1;

    void SmallCharacters()
    {
      if (iCnt <= 6 )
      {
        System.out.print(ch+"\t" );
        iCnt ++;
        ch++;
        SmallCharacters();
      }
    }
}

public class a32_5 {
    public static void main(String a[])
    {
        pattern pobj = new pattern();
        pobj.SmallCharacters();
        System.out.println();
    }
}
/*
▲ Assignment_32 main › java a32_5.java
a	b	c	d	e	f	
▲ Assignment_32 main › 
*/

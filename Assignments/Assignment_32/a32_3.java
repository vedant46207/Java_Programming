class pattern{
    int iCnt =5;

    void Numbers()
    {
      if (iCnt >= 1)
      {
        System.out.print(iCnt+"\t" );
        iCnt --;
        Numbers();
      }
    }
}

public class a32_3 {
    public static void main(String a[])
    {
        pattern pobj = new pattern();
        pobj.Numbers();
        System.out.println();
    }
}
/*
▲ Assignment_32 main › java a32_3.java
5	4	3	2	1	
▲ Assignment_32 main › 
*/

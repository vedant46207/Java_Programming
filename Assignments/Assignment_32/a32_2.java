class pattern{
    int iCnt =1;

    void Numbers()
    {
      if (iCnt <= 5)
      {
        System.out.print(iCnt+"\t" );
        iCnt ++;
        Numbers();
      }
    }
}

public class a32_2 {
    public static void main(String a[])
    {
        pattern pobj = new pattern();
        pobj.Numbers();
        System.out.println();
    }
}
/*
▲ Assignment_32 main › java a32_2.java
1	2	3	4	5	
▲ Assignment_32 main › 


*/

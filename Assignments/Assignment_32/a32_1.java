class pattern
{
    static int iCnt =0;
    void stars()
    {   
        if(iCnt <= 4 )
        {
            System.out.print("*\t");
            iCnt ++;
            stars();
        }

    }
}


public class a32_1 {

    public static void main(String a[])
    {
        pattern pobj = new pattern();
        pobj.stars();
        System.out.println();

    }
}
/*
▲ Assignment_32 main › java a32_1.java
*	*	*	*	*	
▲ Assignment_32 main ›
*/

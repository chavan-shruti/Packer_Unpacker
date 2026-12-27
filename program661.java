class program661
{
 public static void main( String a [])
 {
    
    String str = "  abc   de  fgh   " ;   

    System.out.println(str);      //_ _ abc_ _ _de_fgh_ _ _
     str = str.trim();            //abc_ _ _de_fgh
    System.out.println(str);

     str = str.replaceAll("  "," ");       // 2 whitespace repalced by 1 whitespace
    System.out.println(str);
   



 }

}
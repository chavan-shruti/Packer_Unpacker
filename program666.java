class program666
{
 public static void main( String a [])
 {
    
   String str = "   india  is  my  country   ";

//  str = str.trim() ;   
                     
   str=str.replaceAll("\\s+", " ");             

    String Arr[] = str.split(" ") ;                        
 
    System.out.println(Arr.length);
 }

}
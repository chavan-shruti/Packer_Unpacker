// Tokenization : 

class program665 
{
 public static void main( String a [])
 {
    
   String str = "   india  is  my  country   ";

   str = str.trim() ;                       //start-end ws cut jlya 
   str=str.replaceAll("\\s+", " ");             // multiple ws inbtwn cut jla 

    String Arr[] = str.split(" ") ;           // space is de=limitor here              
 
    System.out.println(Arr.length);
 }

}
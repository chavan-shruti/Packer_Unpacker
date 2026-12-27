//Mavellous.txt 1987 

class program672
{
 public static void main( String a[])
 {
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////
 
    // Code used for PACKING 

   String Fname = "Marvellous.txt";         // name of file 14 byte 
   int Fsize = 1987 ;             //files ch size  bytes 
   int iCnt =0 ; 
 
   String Header = Fname +" "+Fsize ;  //shikka   // space =  1byte , tf 14 + 1 + 4 = 19  bytes 

   System.out.println(Header);
   System.out.println(Header.length());
    

   // 100 byte header 
  for (iCnt=Header.length() ; iCnt < 100  ; iCnt++)
  {
    Header = Header +" " ;
  }

  System.out.println(Header);
  System.out.println(Header.length());

  ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

  //Code used for UNPACKING 

  Header = Header.trim();  // trim mul ws janar //100 - 19 = ws janar

 System.out.println(Header);
 System.out.println(Header.length());        // 19 byte 
    
String Tokens[] = Header.split(" ") ;   // space sapdli ki cut kara

System.out.println("file name is : "+Tokens[0]);
System.out.println("File size is : "+Tokens[1]); 
  
 }

}


/*
 token :

 1. file name : string 
 2. file size : string  


*/
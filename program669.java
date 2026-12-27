//A.txt 10 

class program669 
{
 public static void main( String a[])
 {
    
   String Fname = "A.txt";
   int Fsize = 10 ;
   int iCnt = 0  ;
 
   String Header = Fname +" "+Fsize ;  //shikka  

   System.out.println(Header);
   System.out.println(Header.length());
    
  for (iCnt=Header.length() ; iCnt < 100  ; iCnt++)
  {
    Header = Header +" " ;
  }
   
   

  System.out.println(Header);
  System.out.println(Header.length());
  
 }

}


/*
  iCnt starting is different from different file , there for icnt ch start = header.length


*/
//File IO 

import java.io.* ;
import java.util.* ;


class program674
{
 public static void main( String a[])  throws Exception 
 {
    FileOutputStream foobj = null ;
    File fobj = new File("Pune.txt"); 

     if ( ! fobj.exists() )             // file nahi , mnuhu =n create keli 
     { 
        fobj.createNewFile();
        System.out.println("FIle created sucesffully ") ;
     }
    
        foobj = new FileOutputStream(fobj);
          
        foobj.write("Jay Ganesh..."); 


     
     close.fobj();
     close.foobj();
 }

}


/*
 write into file 


*/
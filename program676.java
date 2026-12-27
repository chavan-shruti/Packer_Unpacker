//File IO 

import java.io.* ;
import java.util.* ;


class program676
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
          

        String Data = "Shruti ... ";
        byte bData[] = Data.getBytes();

        foobj.write(bData); 


      
  
     foobj.close(); 
 }

}


/*
 write into file 


*/
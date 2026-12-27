//File IO 
//Folder 

import java.io.* ;
import java.util.* ;


class program682
{
 public static void main( String a[]) throws Exception 
 {
    String FolderName = "Demo" ;

    File fobj = new File(FolderName) ;                   // folder is trated as file 

    if (fobj.exists() && fobj.isDirectory())
    {
        System.out.println("Folder is present ");

         File fArr[] = fobj.listFiles() ;                // object of A.text , b.txt , c.txt  

         System.out.println("Number of file in the folder are : "+fArr.length);    //3 
    }

    else
    {
        System.out.println("Folder is Not present");

    }


 }

}

/*
 list file :
 folder madhlya che  file object deto
 
  // object of A.text , b.txt , c.txt  

  te object File chya array madeh yeo

*/
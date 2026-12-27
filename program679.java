//File IO 
//Folder 

import java.io.* ;
import java.util.* ;


class program679
{
 public static void main( String a[]) throws Exception 
 {
    String FolderName = "Demo" ;

    File fobj = new File(FolderName) ;                   // folder is trated as file 

    if (fobj.exists())
    {
        System.out.println("Folder is present ");
    }

    else
    {
        System.out.println("Folder is Not present");

    }


 }

}


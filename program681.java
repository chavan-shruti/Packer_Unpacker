//File IO 
//Folder 

import java.io.* ;
import java.util.* ;


class program681
{
 public static void main( String a[]) throws Exception 
 {
    String FolderName = "Demo" ;

    File fobj = new File(FolderName) ;                   // folder is trated as file 

    if (fobj.exists() && fobj.isDirectory())
    {
        System.out.println("Folder is present ");
    }

    else
    {
        System.out.println("Folder is Not present");

    }


 }

}

/*
 fobj.exists()  : nav check kart 
 fobj.isDirectory() : tyachya ch nav ch folder pn ahe ka check kart 

 double check method

 folder is known as Directory 


*/
//File IO 
//Folder 

import java.io.* ;
import java.util.* ;


class program683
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

         for (int i = 0 ;  i < fArr.length ; i++)
         {
            System.out.println("File name : "+fArr[i].getName()+ " " +"File Size : "+fArr[i].length());
         }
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

  getName : file cha nav pn yebnr
  te object File chya array madeh yeo
  array aslya mul loop pn lvta yenr 
*/